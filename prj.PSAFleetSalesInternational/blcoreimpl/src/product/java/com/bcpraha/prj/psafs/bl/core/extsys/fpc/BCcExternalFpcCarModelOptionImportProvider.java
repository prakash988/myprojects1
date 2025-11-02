package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalFpcCarModelOptionImportProvider}
 * </p>
 * <p>
 * Description: External FPC car line import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.01.2023 19:02
 */
@Service
public class BCcExternalFpcCarModelOptionImportProvider extends BCcExternalCommonImportProvider
		implements BCiExternalFpcCommonAfterImportProvider {

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCsExternalFpcImportUtils.processData(
				() -> fpcDAO.getExternalFpcCarModelOptionItemList(
						aConfiguration.getFpcMarketMandantId(),
						aConfiguration.getMarketMandantId(),
						true,
						false,
						true,
						aExternalSystemLogIdCollection, true),
				aData -> importCarModelOptions(
						aConfiguration.getMarketMandantId(),
						aExternalSystemLogId,
						aData,
						aViolationCollector),
				500,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void importCarModelOptions(
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemLogId,
			List<BCiExternalFpcCarModelOptionItemOTO> aExternalFpcCarModelOptionItemList,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		for (BCiExternalFpcCarModelOptionItemOTO fpcCarModelOptionItemOTO : aExternalFpcCarModelOptionItemList) {
			BCcExternalCarModelOptionEO externalCarModelOptionEO = carModelDAO.findExternalCarModelOption(
					aMarketMandantId,
					fpcCarModelOptionItemOTO.getCarModelOptionCode());

			if (externalCarModelOptionEO == null) {
				externalCarModelOptionEO = new BCcExternalCarModelOptionEO();
				externalCarModelOptionEO.setMarketMandant(marketMandantEO);
				externalCarModelOptionEO.setCarModelOptionCode(fpcCarModelOptionItemOTO.getCarModelOptionCode());
				externalCarModelOptionEO.setImportedManually(false);
				externalCarModelOptionEO.setSortOrder(1);
				externalCarModelOptionEO.setIncomplete(false);
			}
			BCcExternalCarModelOptionCategoryEO externalCarModelOptionCategoryEO = null;
			if (fpcCarModelOptionItemOTO.getExternalOptionCategoryId() != null) {
				externalCarModelOptionCategoryEO = carModelDAO.getExternalCarModelOptionCategory(
						fpcCarModelOptionItemOTO.getExternalOptionCategoryId(),
						LockMode.NONE);
			}

			BCnCarModelOptionType carModelOptionType = resolveOptionType(
					fpcCarModelOptionItemOTO.getOptionalCategoryCode(),
					fpcCarModelOptionItemOTO.getDescriptionTypeExtColor());

			boolean isChanged = updateValue(
					fpcCarModelOptionItemOTO.getCarModelOptionName(),
					externalCarModelOptionEO.getCarModelOptionName(),
					externalCarModelOptionEO::setCarModelOptionName,
					false);
			isChanged = updateValue(
					externalCarModelOptionCategoryEO,
					externalCarModelOptionEO.getExternalCarModelOptionCategory(),
					externalCarModelOptionEO::setExternalCarModelOptionCategory,
					isChanged);
			isChanged = updateValue(
					carModelOptionType,
					externalCarModelOptionEO.getCarModelOptionType(),
					externalCarModelOptionEO::setCarModelOptionType,
					isChanged);
			isChanged = updateValue(
					carModelOptionType,
					externalCarModelOptionEO.getCarModelOptionType(),
					externalCarModelOptionEO::setCarModelOptionType,
					isChanged);

			if (isChanged || externalCarModelOptionEO.getExternalCarModelOptionId() == null) {
				externalCarModelOptionEO.setImportDate(externalSystemLogEO.getPerformedAt());
			}

			validateAndInsertOrUpdate(
					externalCarModelOptionEO,
					List.of(marketMandantEO.getMarketMandantId().toString(), fpcCarModelOptionItemOTO.getCarModelOptionCode()),
					carModelDAO::insertExternalCarModelOption,
					aViolationCollector);

		}

	}

	private BCnCarModelOptionType resolveOptionType(String aOptionCategoryCode, String aDescriptionTypeExtColor) {

		if (BCsCommonDaoConsts.FPC_OPTION_COLOR_CODE.equals(aOptionCategoryCode)) {
			if (StringUtils.containsIgnoreCase(aDescriptionTypeExtColor, "Metallic")) {
				return BCnCarModelOptionType.METALLIC_PAINT;
			}

			return BCnCarModelOptionType.COLOR_AND_TRIM;
		}
		else if (BCsCommonDaoConsts.FPC_OPTION_PACKAGE_CODE.equals(aOptionCategoryCode)) {
			return BCnCarModelOptionType.PACKAGE;
		}
		return BCnCarModelOptionType.OPTION;
	}

}
