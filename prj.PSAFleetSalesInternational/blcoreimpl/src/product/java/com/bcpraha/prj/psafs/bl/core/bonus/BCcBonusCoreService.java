package com.bcpraha.prj.psafs.bl.core.bonus;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.car.BCxCarModelOverlappingException;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.core.car.BCcCarModelHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcBonusCoreService}
 * </p>
 * <p>
 * Description: Bonus Core Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/29/2021 11:50 AM
 */
@Service
public class BCcBonusCoreService extends BCcCommonCoreService implements BCiBonusCoreService {

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Autowired
	private BCcCarModelHelper carModelHelper;

	@Autowired
	private BCcBonusPaymentProvider bonusPaymentProvider;

	@Override
	public BCcDataId resolveBonusOwner(BCcDataId aBonusId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		BCcUserEO userEO = resolveBonusOwner(bonusEO);
		return userEO != null ? userEO.getUserId() : null;
	}

	private BCcUserEO resolveBonusOwner(BCcBonusEO aBonusEO) {

		BCcUserEO userEO;
		if (aBonusEO.getKamDistrict() != null) {
			userEO = aBonusEO.getKamDistrict().getResponsibleUser();
		}
		else if (aBonusEO.getSalesArea() != null) {
			userEO = aBonusEO.getSalesArea().getResponsibleUser();
		}
		else {
			return null;
		}

		return userEO;
	}

	@Override
	public void updateBonus(BCiSessionUser aSessionUser, BCcDataId aBonusId) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
		BCnBonusState bonusState = bonusEO.getBonusState();

		if ((BCnBonusState.ACTIVE.equals(bonusState)
				|| BCnBonusState.RELEASED.equals(bonusState)
				|| BCnBonusState.EXPIRED.equals(bonusState))) {

			if (currentDate.after(bonusEO.getValidUntil())) {
				bonusState = BCnBonusState.EXPIRED;
			}
			else if (currentDate.after(bonusEO.getValidSince())) {
				bonusState = BCnBonusState.ACTIVE;
			}
			else if (currentDate.before(bonusEO.getValidSince())) {
				bonusState = BCnBonusState.RELEASED;
			}
		}

		boolean bonusStateChanged = !BCsObjectUtils.objectsEqual(bonusState, bonusEO.getBonusState());

		if (bonusStateChanged) {
			BCiDaoManager daoManager = getDaoManager();
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();

			BCcUserEO currentUserEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			bonusEO.setBonusState(bonusState);

			bonusEO.setChangedBy(currentUserEO);
			bonusEO.setChangedAt(currentDate);

			externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.BONUS_UPDATE, bonusEO.getBonusId());
		}
	}

	@Override
	public void updateBonusPayments(BCcDataId aBonusId) {
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.PESSIMISTIC_WRITE);

		BCnBonusState bonusState = bonusEO.getBonusState();
		if (!BCnBonusState.ACTIVE.equals(bonusState) && !BCnBonusState.RELEASED.equals(bonusState)
				&& !BCnBonusState.EXPIRED.equals(bonusState)) {
			return;
		}

		if (bonusEO.isBonusSaleEvaluationUpdateRequired()) {
			bonusPaymentProvider.updateBonusSaleEvaluations(bonusEO);
		}
		if (bonusEO.isBonusPaymentUpdateRequired()) {
			bonusPaymentProvider.updateBonusSalePayments(bonusEO);
		}
	}

	@Override
	public void validateBonusCarModels(BCcDataId aBonusId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		List<BCcCarModelEO> carModelList = bonusEO.getBonusCarModelCollection().stream()
				.filter(e -> !e.isDeleted())
				.map(BCcBonusCarModelEO::getCarModel)
				.collect(Collectors.toList());
		validateCarModels(
				bonusEO,
				carModelList,
				BCsLocalizator.getText(BCrgPSAFSBundle.BONUS_CORE_OVERLAPPINGMODELSMSG),
				BCsLocalizator.getText(BCrgPSAFSBundle.BONUS_CORE_OVERLAPPINGMODELSSUGGESTION));

	}

	@Override
	public void validateBonusCarModels(BCcDataId aBonusId, List<BCcDataId> aCarModelIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
		List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(aCarModelIdList);

		validateCarModels(
				bonusEO,
				carModelList,
				BCsLocalizator.getText(BCrgPSAFSBundle.BONUS_CORE_OVERLAPPINGMODELMSG),
				BCsLocalizator.getText(BCrgPSAFSBundle.BONUS_CORE_OVERLAPPINGMODELSUGGESTION));

	}

	private void validateCarModels(BCcBonusEO aBonusEO, List<BCcCarModelEO> aCarModelList, String aMessage, String aSuggestion) {

		List<BCcCarModelEO> invalidCarModelList = carModelHelper.validateCarModelSet(aCarModelList);
		if (invalidCarModelList.isEmpty()) {
			return;
		}

		List<BCxCarModelOverlappingException.BCcCarModel> exceptionCarModelList = invalidCarModelList.stream().map(e -> new BCxCarModelOverlappingException.BCcCarModel(
				e.getCarModelId(),
				e.getCarModelName(),
				e.getCarModelCode(),
				aBonusEO.getValidSince(),
				aBonusEO.getValidUntil())).collect(Collectors.toList());

		BCxCarModelOverlappingException.BCcOverlappingPeriod overlappingPeriod = new BCxCarModelOverlappingException.BCcOverlappingPeriod(
				aBonusEO.getValidSince(),
				aBonusEO.getValidUntil(),
				exceptionCarModelList);

		throw new BCxCarModelOverlappingException(
				null,
				null,
				aMessage,
				aSuggestion,
				List.of(overlappingPeriod));

	}

	@Override
	public boolean resolveIsBonusCarModelRelevant(BCcDataId aBonusId, BCcDataId aCarModelId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		boolean isRelevant = bonusEO.getBonusProtocolCollection().stream()
				.map(BCcBonusProtocolEO::getProtocol)
				.flatMap(p -> p.getProtocolCarModelCollection().stream()
						.filter(e -> !e.isDeleted()))
				.map(BCcProtocolCarModelEO::getProtocolBaseConditionCarModel)
				.map(BCcProtocolBaseConditionCarModelEO::getCarModel)
				.distinct()
				.anyMatch(aCarModelEO -> {
					if (BCsObjectUtils.objectsEqual(aCarModelEO, carModelEO)) {
						return true;
					}
					List<BCcCarModelEO> overlappingCarModelList = carModelHelper.validateCarModelSet(List.of(aCarModelEO, carModelEO));
					return !overlappingCarModelList.isEmpty();
				});

		return isRelevant;
	}
}