package com.bcpraha.prj.sdsc.bl.core.prize;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.CellType;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiConcurrencyAdvisor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalExecutor;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.datamng.parser.excel.BCcExcelParser;
import com.bcpraha.common.util.datamng.parser.excel.BCiExcelParser;
import com.bcpraha.common.util.datamng.parser.excel.BCiExcelTypeConverter;
import com.bcpraha.common.util.datamng.parser.excel.mapping.BCcExcelAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineNotificationType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCcgdPrizeRefusalDeadlineNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCcgdWonPrizeNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCigdPrizeRefusalDeadlineNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCigdWonPrizeNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterValueEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeNotificationEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcPrizeCoreService}
 * </p>
 * <p>
 * Description: Prize core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.05.2019 14:42
 */
@Service
public class BCcPrizeCoreService extends BCcCommonCoreService implements BCiPrizeCoreService {

	@Autowired
	private BCiWonPrizeNotificationMailService wonPrizeNotificationMailService;

	@Autowired
	private BCiPrizeRefusalDeadlineNotificationService prizeRefusalDeadlineNotificationService;

	@Autowired
	private BCiConcurrencyAdvisor concurrencyAdvisor;

	@Autowired
	private BCiTransactionalExecutor transactionalExecutor;

	@Override
	public BCcDataId createWonPrize(
			BCcDataId aPrizeDefinitionId,
			BCcDataId aSalesmanId,
			BCcDataId aLotteryDrawId,
			BCcDataId aTrophyEvaluationId) {

		BCiDaoManager daoManager = getDaoManager();

		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);
		BCcPrizeDefinitionEO prizeDefinitionEO = prizeDAO.getPrizeDefinition(aPrizeDefinitionId, LockMode.NONE);

		BCcLotteryDrawEO lotteryDrawEO = aLotteryDrawId != null ? lotteryDAO.getLotteryDraw(aLotteryDrawId, LockMode.NONE) : null;
		BCcTrophyEvaluationEO trophyEvaluationEO =
				aTrophyEvaluationId != null ? trophyDAO.getTrophyEvaluation(aTrophyEvaluationId, LockMode.NONE) : null;

		Integer prizeCount = calculatePrizeCount(prizeDefinitionEO, trophyEvaluationEO);

		return createWonPrizeWithPossibleAcceptance(prizeDefinitionEO, salesmanEO, lotteryDrawEO, trophyEvaluationEO, null, null, prizeCount);
	}

	private BCcDataId createWonPrizeWithPossibleAcceptance(
			BCcPrizeDefinitionEO aPrizeDefinitionEO,
			BCcSalesmanEO aSalesmanEO,
			BCcLotteryDrawEO aLotteryDrawEO,
			BCcTrophyEvaluationEO aTrophyEvaluationEO,
			BCcUserEO aUserEO,
			Date aPrizeAcceptedAt,
			Integer aPrizeCount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		validateNewPrize(aPrizeDefinitionEO, aTrophyEvaluationEO, aLotteryDrawEO, aSalesmanEO, aPrizeCount);

		BigDecimal price = BCsCommonUtils.multiplyBigDecimals(
				aPrizeDefinitionEO.getPrice(),
				BigDecimal.valueOf(aPrizeCount.longValue()),
				2,
				false);

		Date refusalDeadline = resolveRefusalDeadline(aPrizeDefinitionEO);
		boolean isTaxationPaidBySeat = resolveIsTaxationPaidBySeat(
				aPrizeDefinitionEO.getDepartmentId(),
				aSalesmanEO,
				aPrizeDefinitionEO.getPrizeAvailableAt(),
				price);

		BCnPrizeState prizeState;
		BCcUserEO userEO;

		if (aPrizeAcceptedAt == null) {
			prizeState = BCnPrizeState.NEW;
			userEO = null;
		}
		else {
			prizeState = BCnPrizeState.ACCEPTED;
			userEO = aUserEO;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcPrizeEO prizeEO = new BCcPrizeEO();
		prizeEO.setPrizeDefinition(aPrizeDefinitionEO);
		prizeEO.setSalesman(aSalesmanEO);
		prizeEO.setWonAt(currentDate);
		prizeEO.setPrizeState(prizeState);
		prizeEO.setPrizeCount(aPrizeCount);
		prizeEO.setPrizeAvailableAt(aPrizeDefinitionEO.getPrizeAvailableAt());
		prizeEO.setAcceptedBy(userEO);
		prizeEO.setAcceptedAt(aPrizeAcceptedAt);
		prizeEO.setRefusalDeadline(refusalDeadline);
		prizeEO.setRefusedBy(null);
		prizeEO.setRefusedAt(null);
		prizeEO.setRefusedPrizeCount(null);
		prizeEO.setTaxPaidBySeat(isTaxationPaidBySeat);
		prizeEO.setActive(true);
		prizeEO.setDescription(null);
		prizeEO.setLotteryDraw(aLotteryDrawEO);
		prizeEO.setTrophyEvaluation(aTrophyEvaluationEO);
		prizeEO.setOriginalPrize(null);
		prizeEO = prizeDAO.insertPrize(prizeEO);

		sendWonPrizeNotification(prizeEO);

		return prizeEO.getPrizeId();
	}

	private void validateNewPrize(
			BCcPrizeDefinitionEO aPrizeDefinitionEO,
			BCcTrophyEvaluationEO aTrophyEvaluationEO,
			BCcLotteryDrawEO aLotteryDrawEO,
			BCcSalesmanEO aSalesmanEO,
			Integer aPrizeCount) {

		if (aLotteryDrawEO != null && aTrophyEvaluationEO != null) {
			throw new IllegalArgumentException("The new prize should be created either from LotteryDraw or from TrophyEvaluation.");
		}

		if (aTrophyEvaluationEO != null) {

			if (Boolean.TRUE.equals(aTrophyEvaluationEO.getPresentAwarded()) && aTrophyEvaluationEO.getBonus() != null) {
				throw new IllegalArgumentException("If present awarded is true the thophy evaluation bonus should be null.");
			}

			if (!BCsObjectUtils.objectsEqual(
					aPrizeDefinitionEO.getTrophySaleEvaluationGroup(),
					aTrophyEvaluationEO.getTrophySaleEvaluationGroup())) {
				throw new IllegalArgumentException(
						"The Prize Definition and Trophy Evaluation should belong to the same Trophy Sale Evaluation Group.");
			}

			if (!BCsObjectUtils.objectsEqual(aTrophyEvaluationEO.getSalesman(), aSalesmanEO)) {
				throw new IllegalArgumentException("Salesman Id mismatch.");
			}
		}

		if (aLotteryDrawEO != null) {
			if (!BCsObjectUtils.objectsEqual(aLotteryDrawEO.getSalesman(), aSalesmanEO)) {
				throw new IllegalArgumentException("Salesman Id mismatch.");
			}
			if (!BCsObjectUtils.objectsEqual(aLotteryDrawEO.getLotteryPrize(), aPrizeDefinitionEO.getLotteryPrize())) {
				throw new IllegalArgumentException("Lottery Prize Id mismatch.");
			}
		}

		if (aPrizeCount == null || aPrizeCount <= 0 || (aPrizeCount.compareTo(aPrizeDefinitionEO.getPrizeCount()) < 0
				&& !aPrizeDefinitionEO.isPrizeSplitPossible())) {
			throw new IllegalArgumentException("Invalid partially accepted prize parameter.");
		}

	}

	private Integer calculatePrizeCount(BCcPrizeDefinitionEO aPrizeDefinitionEO, BCcTrophyEvaluationEO aTrophyEvaluationEO) {

		Integer prizeCount;

		if (aTrophyEvaluationEO == null || Boolean.TRUE.equals(aTrophyEvaluationEO.getPresentAwarded())) {
			prizeCount = aPrizeDefinitionEO.getPrizeCount();
		}
		else {
			BigDecimal trophyCountEvaluationPrice = aTrophyEvaluationEO.getBonus().divide(aPrizeDefinitionEO.getPrice(), RoundingMode.CEILING);

			if (Math.max(0, trophyCountEvaluationPrice.stripTrailingZeros().scale()) != 0) {

				throw new IllegalArgumentException(String.format(
						"Prize count for the new prize canmnot be calculated. The resulted value should be a rounded number. Trophy count evaluation price = [%.2f]/[%.2f]=[%.2f]",
						aTrophyEvaluationEO.getBonus(),
						aPrizeDefinitionEO.getPrice(),
						trophyCountEvaluationPrice));
			}
			else {
				prizeCount = trophyCountEvaluationPrice.intValue();
			}
		}

		return prizeCount;
	}

	@Override
	public void modifyPrizeAssignation(
			BCiSessionUser aSessionUser,
			BCcDataId aPrizeId,
			BCcDataId aSalesmanId,
			Date aWonAt,
			Integer aPrizeCount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		BCcPrizeEO prizeEO = prizeDAO.getPrize(aPrizeId, LockMode.NONE);
		BCcPrizeDefinitionEO prizeDefinitionEO = prizeEO.getPrizeDefinition();

		validatePrizeCount(prizeEO, aPrizeCount);

		if (aPrizeCount.compareTo(prizeEO.getPrizeCount()) < 0) {
			createPrize(aSessionUser, prizeEO, BCnPrizeState.FREE, prizeEO.getPrizeCount() - aPrizeCount);
		}

		BigDecimal totalPrice = resolvePrizeTotalPrice(prizeEO);

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);
		boolean isTaxationPaidBySeat = resolveIsTaxationPaidBySeat(
				prizeDefinitionEO.getDepartmentId(),
				salesmanEO,
				prizeEO.getPrizeAvailableAt(),
				totalPrice);
		boolean salesmanChanged = !BCsObjectUtils.objectsEqual(salesmanEO, prizeEO.getSalesman());

		prizeEO.setPrizeCount(aPrizeCount);
		prizeEO.setWonAt(aWonAt);
		prizeEO.setTaxPaidBySeat(isTaxationPaidBySeat);

		if (salesmanChanged) {
			Date refusalDeadline = resolveRefusalDeadline(prizeDefinitionEO);
			prizeEO.setRefusalDeadline(refusalDeadline);

			prizeEO.setSalesman(salesmanEO);
			prizeEO.setPrizeState(BCnPrizeState.NEW);
			prizeEO.setAcceptedBy(null);
			prizeEO.setWonAt(aWonAt);
			prizeEO.setAcceptedAt(null);
			prizeEO.setRefusedAt(null);
			prizeEO.setRefusedBy(null);
			prizeEO.setRefusedPrizeCount(null);

			List<BCcPrizeNotificationEO> prizeNotificationsToRemove = new ArrayList<>(prizeEO.getPrizeNotificationCollection());
			prizeNotificationsToRemove.forEach(prizeDAO::deletePrizeNotification);

			sendWonPrizeNotification(prizeEO);
		}

	}

	private void sendWonPrizeNotification(BCcPrizeEO aPrizeEO) {

		BCcUserEO userEO = aPrizeEO.getSalesman().getUser();
		BCcDepartmentEO departmentEO = aPrizeEO.getPrizeDefinition().getDepartment();
		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
			@Override
			public void afterCommit() {
				try {
					concurrencyAdvisor.executeAdvisedWrapped(new BCiCommonAdvisedCommand<Void>() {

						@Override
						public String getDescription() {
							return "Won prize notification sending";
						}

						@Override
						public Void execute() {
							return transactionalExecutor.executeInNewTransaction(() -> {

								wonPrizeNotificationMailService.sendEmail(() -> {

											BCigdWonPrizeNotificationMailDataOTO wonPrizeNotificationMailDataOTO = new BCcgdWonPrizeNotificationMailDataOTO();

											wonPrizeNotificationMailDataOTO.setDepartment(departmentEO.getDepartment());
											wonPrizeNotificationMailDataOTO.setFirstName(userEO.getFirstName());
											wonPrizeNotificationMailDataOTO.setLastName(userEO.getLastName());
											wonPrizeNotificationMailDataOTO.setTo(userEO.getSalesCompetitionEmail());

											return wonPrizeNotificationMailDataOTO;
										}
								);

								return null;
							});
						}
					});

				}
				catch (Throwable ex) {
					getLog().error("Won prize notification sending failed! [" + userEO.getUserId() + "]!", ex);
				}
			}
		});

	}

	@Override
	public void acceptPrize(BCiSessionUser aSessionUser, BCcDataId aPrizeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcPrizeEO prizeEO = prizeDAO.getPrize(aPrizeId, LockMode.NONE);
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		if (prizeEO.getSalesman() == null) {
			throw new IllegalArgumentException("Prize without salesman cant be assigned!");
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BigDecimal totalPrice = resolvePrizeTotalPrice(prizeEO);
		boolean isTaxationPaidBySeat = resolveIsTaxationPaidBySeat(
				prizeEO.getPrizeDefinition().getDepartmentId(),
				prizeEO.getSalesman(),
				prizeEO.getPrizeAvailableAt(),
				totalPrice);

		prizeEO.setPrizeState(BCnPrizeState.ACCEPTED);
		prizeEO.setAcceptedBy(userEO);
		prizeEO.setAcceptedAt(currentDate);
		prizeEO.setRefusedAt(null);
		prizeEO.setRefusedBy(null);
		prizeEO.setTaxPaidBySeat(isTaxationPaidBySeat);
	}

	@Override
	public BCcDataId partiallyAcceptPrize(
			BCiSessionUser aSessionUser, BCcDataId aPrizeId, Integer aAcceptedPrizeCount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcPrizeEO originalPrizeEO = prizeDAO.getPrize(aPrizeId, LockMode.NONE);

		validatePrizeCount(originalPrizeEO, aAcceptedPrizeCount);

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Integer freePrizeCount = originalPrizeEO.getPrizeCount() - aAcceptedPrizeCount;

		originalPrizeEO.setPrizeState(BCnPrizeState.REFUSED);
		originalPrizeEO.setRefusedBy(userEO);
		originalPrizeEO.setRefusedAt(currentDate);
		originalPrizeEO.setRefusedPrizeCount(originalPrizeEO.getPrizeCount());
		originalPrizeEO.setPrizeCount(freePrizeCount);

		createPrize(aSessionUser, originalPrizeEO, BCnPrizeState.FREE, freePrizeCount);
		BCcDataId partiallyAcceptedPrizeId = createPrize(aSessionUser, originalPrizeEO, BCnPrizeState.ACCEPTED, aAcceptedPrizeCount);

		return partiallyAcceptedPrizeId;
	}

	private void validatePrizeCount(BCcPrizeEO aPrizeEO, Integer aPrizeCount) {
		BCcPrizeDefinitionEO prizeDefinitionEO = aPrizeEO.getPrizeDefinition();
		if (aPrizeCount == null || aPrizeCount <= 0 || aPrizeCount.compareTo(aPrizeEO.getPrizeCount()) > 0
				|| (!prizeDefinitionEO.isPrizeSplitPossible() && aPrizeCount.compareTo(prizeDefinitionEO.getPrizeCount()) < 0)) {
			throw new IllegalArgumentException("Invalid partially accepted prize parameter.");
		}
	}

	@Override
	public void refusePrize(BCiSessionUser aSessionUser, BCcDataId aPrizeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcPrizeEO originalPrizeEO = prizeDAO.getPrize(aPrizeId, LockMode.NONE);

		originalPrizeEO.setPrizeState(BCnPrizeState.REFUSED);
		originalPrizeEO.setRefusedBy(userEO);
		originalPrizeEO.setRefusedAt(currentDate);
		originalPrizeEO.setRefusedPrizeCount(originalPrizeEO.getPrizeCount());

		/* HPTASK simon.kohout 22.05.2019 15:28 common solution? */
		boolean createFreePrize = originalPrizeEO.getTrophyEvaluation() == null;
		BCcLotteryDrawEO lotteryDrawEO = originalPrizeEO.getLotteryDraw();

		if (lotteryDrawEO != null) {

			BCcLotteryPeriodEO lotteryPeriodEO = lotteryDrawEO.getLotteryPeriod();
			if (!currentDate.before(lotteryPeriodEO.getValidSince()) && !currentDate.after(lotteryPeriodEO.getValidUntil())) {

				lotteryDrawEO.setDrawState(BCnLotteryDrawState.FREE);
				lotteryDrawEO.setDrawDate(null);
				lotteryDrawEO.setSalesman(null);
				lotteryDrawEO.setUsedCoins(null);
				lotteryDrawEO.setUsedExtraCoins(null);
				lotteryDrawEO.setUsedLotteryTickets(null);
				lotteryDrawEO.setUsedExtraLotteryTickets(null);
				originalPrizeEO.setLotteryDraw(null);

				Collection<BCcLotteryPrizeParameterValueEO> lotteryPrizeParameterValueCollection = new ArrayList<>(lotteryDrawEO.getLotteryPrizeParameterValueCollection());
				BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
				lotteryPrizeParameterValueCollection.forEach(lotteryDAO::deleteLotteryPrizeParameterValue);

				createFreePrize = false;
			}
		}

		if (createFreePrize) {
			createPrize(aSessionUser, originalPrizeEO, BCnPrizeState.FREE, originalPrizeEO.getPrizeCount());
		}
	}

	private BCcDataId createPrize(
			BCiSessionUser aSessionUser,
			BCcPrizeEO aOriginalPrizeEO,
			BCnPrizeState aNewPrizeState,
			Integer aPrizeCount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Integer originalPrizeCount = BCnPrizeState.REFUSED.equals(aOriginalPrizeEO.getPrizeState())
				? aOriginalPrizeEO.getRefusedPrizeCount()
				: aOriginalPrizeEO.getPrizeCount();
		if (aPrizeCount == null || aPrizeCount.compareTo(originalPrizeCount) > 0) {
			throw new IllegalArgumentException("Invalid prize count!");
		}

		BCcSalesmanEO salesmanEO;
		BCcUserEO acceptedBy;
		Date acceptedAt;
		BCcUserEO refusedBy;
		Date refusedAt;
		Integer refusedPrizeCount;
		Date wonAt;

		if (BCnPrizeState.FREE.equals(aNewPrizeState)) {
			salesmanEO = null;
			acceptedBy = null;
			acceptedAt = null;
			refusedBy = null;
			refusedAt = null;
			refusedPrizeCount = null;
			wonAt = null;
		}
		else if (BCnPrizeState.ACCEPTED.equals(aNewPrizeState)) {
			salesmanEO = aOriginalPrizeEO.getSalesman();
			acceptedBy = userEO;
			acceptedAt = currentDate;
			refusedBy = null;
			refusedAt = null;
			refusedPrizeCount = null;
			wonAt = aOriginalPrizeEO.getWonAt();
		}
		else if (BCnPrizeState.REFUSED.equals(aNewPrizeState)) {
			salesmanEO = aOriginalPrizeEO.getSalesman();
			acceptedBy = null;
			acceptedAt = null;
			refusedBy = userEO;
			refusedAt = currentDate;
			refusedPrizeCount = aPrizeCount;
			wonAt = aOriginalPrizeEO.getWonAt();
		}
		else {
			throw new IllegalArgumentException("Unsupported prize state! [" + aNewPrizeState + "]");
		}

		BCcPrizeDefinitionEO prizeDefinitionEO = aOriginalPrizeEO.getPrizeDefinition();
		Date refusalDeadline = resolveRefusalDeadline(prizeDefinitionEO);

		BCcPrizeEO newPrizeEO = new BCcPrizeEO();
		newPrizeEO.setPrizeDefinition(prizeDefinitionEO);
		newPrizeEO.setSalesman(salesmanEO);
		newPrizeEO.setWonAt(wonAt);
		newPrizeEO.setPrizeState(aNewPrizeState);
		newPrizeEO.setPrizeCount(aPrizeCount);
		newPrizeEO.setPrizeAvailableAt(aOriginalPrizeEO.getPrizeAvailableAt());
		newPrizeEO.setAcceptedBy(acceptedBy);
		newPrizeEO.setAcceptedAt(acceptedAt);
		newPrizeEO.setRefusedBy(refusedBy);
		newPrizeEO.setRefusedAt(refusedAt);
		newPrizeEO.setRefusedPrizeCount(refusedPrizeCount);
		newPrizeEO.setActive(aOriginalPrizeEO.isActive());
		newPrizeEO.setDescription(aOriginalPrizeEO.getDescription());
		newPrizeEO.setRefusalDeadline(refusalDeadline);
		newPrizeEO.setOriginalPrize(aOriginalPrizeEO);

		BigDecimal totalPrice = resolvePrizeTotalPrice(newPrizeEO);
		boolean isTaxationPaidBySeat = resolveIsTaxationPaidBySeat(
				prizeDefinitionEO.getDepartmentId(),
				salesmanEO,
				newPrizeEO.getPrizeAvailableAt(),
				totalPrice);

		newPrizeEO.setTaxPaidBySeat(isTaxationPaidBySeat);
		newPrizeEO = prizeDAO.insertPrize(newPrizeEO);

		for (BCcPrizeDocumentEO prizeDocumentEO : aOriginalPrizeEO.getPrizeDocumentCollection()) {
			BCcPrizeDocumentEO newPrizeDocumentEO = new BCcPrizeDocumentEO();
			newPrizeDocumentEO.setPrize(newPrizeEO);
			newPrizeDocumentEO.setDocument(prizeDocumentEO.getDocument());
			prizeDAO.insertPrizeDocument(newPrizeDocumentEO);
		}
		return newPrizeEO.getPrizeId();
	}

	private BigDecimal resolvePrizeTotalPrice(BCcPrizeEO aPrizeEO) {

		BCcPrizeDefinitionEO prizeDefinitionEO = aPrizeEO.getPrizeDefinition();

		BigDecimal totalPrice = BCsCommonUtils.multiplyBigDecimals(
				prizeDefinitionEO.getPrice(),
				BigDecimal.valueOf(aPrizeEO.getPrizeCount()),
				2,
				false);

		return totalPrice;
	}

	private Date resolveRefusalDeadline(BCcPrizeDefinitionEO aPrizeDefinitionEO) {

		BCnPrizeRefusalDeadlineType prizeRefusalDeadlineType = aPrizeDefinitionEO.getPrizeRefusalDeadlineType();

		Date refusalDeadline;

		if (BCnPrizeRefusalDeadlineType.NONE.equals(prizeRefusalDeadlineType)) {
			refusalDeadline = null;
		}
		else if (BCnPrizeRefusalDeadlineType.ABSOLUTE.equals(prizeRefusalDeadlineType)) {
			refusalDeadline = aPrizeDefinitionEO.getRefusalDeadline();
		}
		else if (BCnPrizeRefusalDeadlineType.DAYS.equals(prizeRefusalDeadlineType) || BCnPrizeRefusalDeadlineType.HOURS.equals(
				prizeRefusalDeadlineType)) {

			Calendar calendar = BCsCalendarUtils.getCalendarInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
			Integer refusalDecisionPeriod = aPrizeDefinitionEO.getRefusalDecisionPeriod();

			if (refusalDecisionPeriod == null) {
				throw new IllegalStateException("Invalid refusal decision period!");
			}

			calendar.add(
					BCnPrizeRefusalDeadlineType.DAYS.equals(prizeRefusalDeadlineType) ? Calendar.DAY_OF_WEEK : Calendar.HOUR,
					refusalDecisionPeriod);
			refusalDeadline = calendar.getTime();
		}
		else {
			throw new IllegalStateException("Unsupported refusal deadline type [" + prizeRefusalDeadlineType + "]!");
		}

		return refusalDeadline;
	}

	private boolean resolveIsTaxationPaidBySeat(
			BCcDataId aDepartmentId,
			BCcSalesmanEO aSalesmanEO,
			Date aPrizeAvailableAt,
			BigDecimal aPrizeTotalPrice) {

		if (BCsCommonDaoConsts.MAX_PRICE_WITHOUT_TAX.compareTo(aPrizeTotalPrice) < 0) {
			return false;
		}

		if (aSalesmanEO == null) {
			return true;
		}

		Set<BCcDataId> salesmanIdSet = resolveGroupedSalesmanIdSet(aDepartmentId, aSalesmanEO, true);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.setTime(aPrizeAvailableAt);
		calendar.set(Calendar.DAY_OF_YEAR, 1);
		Date prizeAvailableAtStartDate = BCsDateTimeUtils.getStartOfMonth(calendar);

		calendar.set(Calendar.MONTH, Calendar.DECEMBER);
		Date prizeAvailableAtEndDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();
		List<BCcPrizeEO> prizeList = prizeDAO.getPrizeList(
				aDepartmentId,
				salesmanIdSet,
				null,
				BCnPrizeState.ACCEPTED,
				true,
				prizeAvailableAtStartDate, prizeAvailableAtEndDate);

		BigDecimal previousTotalPrice = prizeList
				.stream()
				.map(e -> {

					BCcPrizeDefinitionEO prizeDefinitionEO = e.getPrizeDefinition();
					Integer prizeCount = e.getPrizeCount();

					BigDecimal price = BCsCommonUtils.multiplyBigDecimals(
							prizeDefinitionEO.getPrice(),
							BigDecimal.valueOf(prizeCount.longValue()),
							2,
							false);

					return price;
				})
				.filter(Objects::nonNull)
				.reduce(BigDecimal::add)
				.orElse(BigDecimal.ZERO);

		BigDecimal totalPrice = BCsCommonUtils.sumBigDecimals(previousTotalPrice, aPrizeTotalPrice);

		if (BCsCommonDaoConsts.MAX_PRICE_WITHOUT_TAX.compareTo(totalPrice) < 0) {
			return false;
		}
		return true;
	}

	@Override
	public void notifyPrizeRefusalDeadline(
			BCiSessionUser aSessionUser,
			BCcDataId aPrizeId,
			BCnPrizeRefusalDeadlineNotificationType aPrizeRefusalDeadlineNotificationType) {

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();
		BCcPrizeEO prizeEO = prizeDAO.getPrize(aPrizeId, LockMode.PESSIMISTIC_WRITE);
		BCcPrizeDefinitionEO prizeDefinitionEO = prizeEO.getPrizeDefinition();
		BCcUserEO userEO = prizeEO.getSalesman().getUser();

		prizeRefusalDeadlineNotificationService.sendEmail(() -> {
			BCigdPrizeRefusalDeadlineNotificationMailDataOTO prizeRefusalDeadlineNotificationMailDataOTO = new BCcgdPrizeRefusalDeadlineNotificationMailDataOTO();
			prizeRefusalDeadlineNotificationMailDataOTO.setUserId(aSessionUser.getUserId());
			prizeRefusalDeadlineNotificationMailDataOTO.setDepartment(prizeDefinitionEO.getDepartment().getDepartment());
			prizeRefusalDeadlineNotificationMailDataOTO.setFirstName(userEO.getFirstName());
			prizeRefusalDeadlineNotificationMailDataOTO.setLastName(userEO.getLastName());
			prizeRefusalDeadlineNotificationMailDataOTO.setTo(userEO.getSalesCompetitionEmail());
			prizeRefusalDeadlineNotificationMailDataOTO.setPrizeId(prizeEO.getPrizeId());
			prizeRefusalDeadlineNotificationMailDataOTO.setPrizeRefusalDeadlineNotificationType(aPrizeRefusalDeadlineNotificationType);

			return prizeRefusalDeadlineNotificationMailDataOTO;
		});
	}

	@Override
	public void importPrizes(BCiSessionUser aSessionUser, BCcDataId aDocumentId, BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDepartmentEO departmentEO = systemDAO.getDepartment(aSessionUser.getCurrentDepartmentId());

		BCiExcelParser<BCiPrizeImportData> parser = new BCcExcelParser<>(
				new BCcExcelAnnotationTranslateMappingStrategy<>(BCcPrizeImportData.class));

		parser.registerConverter(
				BCnPrizeRefusalDeadlineType.class,

				(BCiExcelTypeConverter<BCnPrizeRefusalDeadlineType>) (aCell, aMetadata) -> {

					if (aCell.getCellType() == CellType.STRING) {

						BCnPrizeRefusalDeadlineType prizeRefusalDeadlineType;
						try {
							prizeRefusalDeadlineType = BCnPrizeRefusalDeadlineType.valueOf(aCell.getStringCellValue());
						}
						catch (Exception ex) {
							throw new BCxParsingException(
									"The value [" + aCell.getStringCellValue() + "] could not have been parsed as a BCnPrizeRefusalDeadlineType!", null);
						}

						return prizeRefusalDeadlineType;
					}
					else {
						throw new BCxParsingException(
								"The value [" + aCell.getStringCellValue() + "] could not have been parsed as a BCnPrizeRefusalDeadlineType!", null);
					}
				});

		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);
		byte[] binaryData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());

		try (ByteArrayInputStream is = new ByteArrayInputStream(binaryData)) {
			Map<Map.Entry<Integer, String>, BCcPrizeDefinitionEO> cachedPrizeDefinition = new HashMap<>();

			BCcProgressHolder progressHolder;
			if (aProcessTask != null) {
				int recordCount = parser.resolveRecordCount(is);
				progressHolder = new BCcProgressHolder(aProcessTask, recordCount);
			}
			else {
				progressHolder = null;
			}

			parser.parse(is, prizeExcelItem -> {

				if (prizeExcelItem.getYear() == null || prizeExcelItem.getPrizeName() == null) {
					throw new BCxParsingException(
							"Neither the Year or the Name can be NULL.", null);
				}

				Map.Entry<Integer, String> entry = new AbstractMap.SimpleEntry<>(prizeExcelItem.getYear(), prizeExcelItem.getPrizeName());
				BCcPrizeDefinitionEO prizeDefinitionEO = cachedPrizeDefinition.get(entry);

				if (prizeDefinitionEO == null) {

					prizeDefinitionEO = prizeDAO.findPrizeDefinition(
							prizeExcelItem.getYear(),
							prizeExcelItem.getPrizeName(),
							BCnPrizeType.OTHER);

					if (prizeDefinitionEO == null) {

						String prizeCode = generatePrizeDefinitionCode(
								departmentEO,
								prizeExcelItem.getPrizeName(),
								prizeExcelItem.getYear(),
								BCnPrizeType.OTHER);

						prizeDefinitionEO = new BCcPrizeDefinitionEO();
						prizeDefinitionEO.setDepartment(departmentEO);
						prizeDefinitionEO.setYear(prizeExcelItem.getYear());
						prizeDefinitionEO.setPrizeName(prizeExcelItem.getPrizeName());
						prizeDefinitionEO.setPrizeCode(prizeCode);
						prizeDefinitionEO.setPrizeCount(prizeExcelItem.getPrizeCount());
						prizeDefinitionEO.setPrice(prizeExcelItem.getPrizePrice());
						prizeDefinitionEO.setPrizeRefusalDeadlineType(prizeExcelItem.getRefusalDeadlineType());
						prizeDefinitionEO.setPrizeSplitPossible(prizeExcelItem.getIsPrizeSplitPossible());
						prizeDefinitionEO.setPrizeAvailableAt(prizeExcelItem.getPrizeAvailableAt());
						prizeDefinitionEO.setPrizeType(BCnPrizeType.OTHER);
						prizeDefinitionEO.setRefusalDecisionPeriod(prizeExcelItem.getRefusalDecisionPeriod());
						prizeDefinitionEO.setRefusalDeadline(prizeExcelItem.getRefusalDeadline());

						prizeDAO.insertPrizeDefinition(prizeDefinitionEO);
					}

					cachedPrizeDefinition.put(entry, prizeDefinitionEO);
				}

				if (isPrizeItemValid(prizeExcelItem, prizeDefinitionEO)) {
					importPrizeItem(prizeExcelItem, prizeDefinitionEO);
					prizeDAO.flush();

					if (progressHolder != null) {
						progressHolder.update();
					}
				}
				else {
					throw new BCxParsingException(
							String.format(
									"[year: %d, prize name: %s] has validation errors.",
									prizeExcelItem.getYear(), prizeExcelItem.getPrizeName()), null);
				}
			});

			String[] failedLineNumbers = parser.getFailedLineNumbers();
			if (failedLineNumbers != null && failedLineNumbers.length > 0) {
				throw new IllegalStateException("Prize import failed!, Following rows are invalid :" + StringUtils.join(failedLineNumbers, ";"));
			}

		}
		catch (IOException aException) {
			throw new IllegalStateException("Prize import failed!", aException);
		}

	}

	@Override
	public void updatePrizesTaxation(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		int currentYear = calendar.get(Calendar.YEAR);

		int minYear = getTransactionalConcurrencyMediator().execute(
				() -> {
					List<BCcCompetitionEO> competitionList = competitionDAO.getCompetitionList(
							aSessionUser.getCurrentDepartmentId(),
							null,
							currentDate,
							currentDate,
							null,
							null,
							null,
							null,
							null,
							BCnCompetitionGroupType.SALESMAN_COMPETITION,
							null,
							null,
							null);

					int innerMinYear = competitionList.stream().mapToInt(e -> {
						Date evaluationSince = e.getEvaluationSince();
						calendar.setTime(evaluationSince);
						return calendar.get(Calendar.YEAR);

					}).min().orElse(currentYear);

					return innerMinYear;
				}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Calculates the min. year out of the competition collection.");

		List<BCcDataId> salesmanIdList = getTransactionalConcurrencyMediator().execute(
				() -> salesmanDAO.getSalesmanIdList(null, false, null, null),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Loads salesman id list.");

		IntStream.rangeClosed(minYear, currentYear).forEach(e -> {
			calendar.set(e, Calendar.JANUARY, 1);
			Date startDate = BCsDateTimeUtils.getStartOfMonth(calendar);

			calendar.set(Calendar.MONTH, Calendar.DECEMBER);
			Date endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

			BCcPrizeTaxationYear taxationYear = new BCcPrizeTaxationYear(startDate, endDate);
			for (BCcDataId salesmanId : salesmanIdList) {
				getTransactionalConcurrencyMediator().execute(
						() -> updatePrizesTaxation(aSessionUser.getCurrentDepartmentId(), salesmanId, taxationYear),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Updates prize taxation [" + salesmanId + "]"
				);
			}
		});
	}

	@Override
	public void updatePrizesTaxation(BCiSessionUser aSessionUser, BCcDataId aPrizeDefinitionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		BCcPrizeDefinitionEO prizeDefinitionEO = prizeDAO.getPrizeDefinition(aPrizeDefinitionId, LockMode.NONE);

		List<BCcPrizeEO> prizeList = prizeDAO.getPrizeList(
				prizeDefinitionEO.getDepartmentId(),
				null,
				aPrizeDefinitionId,
				BCnPrizeState.ACCEPTED,
				null,
				null,
				null);

		if (prizeList.isEmpty()) {
			return;
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		Map<BCcPrizeTaxationYear, Set<BCcDataId>> prizeTaxationYearMap = prizeList.stream()
				.collect(Collectors.groupingBy(
						e -> {
							Date prizeAvailableAt = e.getPrizeAvailableAt();
							calendar.setTime(prizeAvailableAt);
							BCcPrizeTaxationYear prizeTaxationYear = resolvePrizeTaxationYear(aSessionUser, calendar.get(Calendar.YEAR));
							return prizeTaxationYear;
						},
						Collectors.mapping(e -> e.getSalesman().getSalesmanId(), Collectors.toSet())));

		prizeTaxationYearMap
				.forEach((key, value) -> value
						.forEach(salesmanId -> updatePrizesTaxation(prizeDefinitionEO.getDepartmentId(), salesmanId, key)));
	}

	private BCcPrizeTaxationYear resolvePrizeTaxationYear(BCiSessionUser aSessionUser, int aYear) {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		calendar.set(aYear, Calendar.JANUARY, 1);
		Date startDate = BCsDateTimeUtils.getStartOfMonth(calendar);

		calendar.set(Calendar.MONTH, Calendar.DECEMBER);
		Date endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		return new BCcPrizeTaxationYear(startDate, endDate);
	}

	private void updatePrizesTaxation(
			BCcDataId aDepartmentId,
			BCcDataId aSalesmanId,
			BCcPrizeTaxationYear aPrizeTaxationYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);
		Set<BCcDataId> salesmanIdSet = resolveGroupedSalesmanIdSet(aDepartmentId, salesmanEO, true);

		List<BCcPrizeEO> prizeList = prizeDAO.getPrizeList(
				aDepartmentId,
				salesmanIdSet,
				null,
				BCnPrizeState.ACCEPTED,
				null,
				aPrizeTaxationYear.getStartDate(), aPrizeTaxationYear.getEndDate());

		BigDecimal sumPreviouslyAcceptedPrizes = BigDecimal.ZERO;
		prizeList.sort(Comparator.comparing(BCcPrizeEO::getPrizeAvailableAt));
		for (BCcPrizeEO prize : prizeList) {

			BCcPrizeDefinitionEO prizeDefinitionEO = prize.getPrizeDefinition();
			Integer prizeCount = prize.getPrizeCount();

			BigDecimal currentPrice = BCsCommonUtils.multiplyBigDecimals(
					prizeDefinitionEO.getPrice(),
					BigDecimal.valueOf(prizeCount.longValue()),
					2,
					false);

			BigDecimal newSum = BCsCommonUtils.sumBigDecimals(sumPreviouslyAcceptedPrizes, currentPrice);

			if (BCsCommonDaoConsts.MAX_PRICE_WITHOUT_TAX.compareTo(newSum) >= 0) {
				sumPreviouslyAcceptedPrizes = newSum;
				prize.setTaxPaidBySeat(true);
			}
			else {
				prize.setTaxPaidBySeat(false);
			}
		}
	}

	private boolean isPrizeItemValid(BCiPrizeImportData aPrizeImportData, BCcPrizeDefinitionEO aPrizeDefinitionEO) {

		if (aPrizeDefinitionEO != null) {
			if (!BCsObjectUtils.objectsEqual(aPrizeDefinitionEO.getPrizeCount(), aPrizeImportData.getPrizeCount())
					|| (aPrizeDefinitionEO.getPrice().compareTo(aPrizeImportData.getPrizePrice()) != 0)
					|| aPrizeDefinitionEO.isPrizeSplitPossible() != aPrizeImportData.getIsPrizeSplitPossible()
					|| !BCsObjectUtils.objectsEqual(aPrizeDefinitionEO.getPrizeAvailableAt(), aPrizeImportData.getPrizeAvailableAt())
					|| !BCsObjectUtils.objectsEqual(aPrizeDefinitionEO.getPrizeRefusalDeadlineType(), aPrizeImportData.getRefusalDeadlineType())
					|| !BCsObjectUtils.objectsEqual(aPrizeDefinitionEO.getRefusalDecisionPeriod(), aPrizeImportData.getRefusalDecisionPeriod())
					|| !BCsObjectUtils.objectsEqual(aPrizeDefinitionEO.getRefusalDeadline(), aPrizeImportData.getRefusalDeadline())) {

				return false;
			}
		}
		else {
			if (BCnPrizeRefusalDeadlineType.NONE.equals(aPrizeImportData.getRefusalDeadlineType())
					&& aPrizeImportData.getRefusalDeadline() != null
					&& aPrizeImportData.getRefusalDecisionPeriod() != null) {
				return false;
			}
			else if (BCnPrizeRefusalDeadlineType.ABSOLUTE.equals(aPrizeImportData.getRefusalDeadlineType())
					&& aPrizeImportData.getRefusalDeadline() == null
					&& aPrizeImportData.getRefusalDecisionPeriod() != null) {
				return false;
			}
			else if (BCnPrizeRefusalDeadlineType.HOURS.equals(aPrizeImportData.getRefusalDeadlineType())
					|| BCnPrizeRefusalDeadlineType.DAYS.equals(aPrizeImportData.getRefusalDeadlineType())
					&& aPrizeImportData.getRefusalDeadline() != null
					&& aPrizeImportData.getRefusalDecisionPeriod() == null) {
				return false;
			}
		}

		return true;
	}

	private void importPrizeItem(BCiPrizeImportData aPrizeImportData, BCcPrizeDefinitionEO aPrizeDefinitionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCcUserEO userEO = systemDAO.findUser(aPrizeImportData.getPortalUserId(), null, false);

		if (userEO == null) {
			throw new IllegalStateException(String.format("User id [%d] could not be found.", aPrizeImportData.getPortalUserId()), null);
		}

		if (!BCnUserState.ACTIVE.equals(userEO.getState())) {
			throw new IllegalStateException("User is not active!");
		}

		BCcSalesmanEO salesmanEO = salesmanDAO.findSalesman(userEO.getUserId());
		if (salesmanEO == null) {
			throw new IllegalStateException(
					String.format("Salesman for the user id [%d] could not be found.", aPrizeImportData.getPortalUserId()),
					null);
		}

		createWonPrizeWithPossibleAcceptance(
				aPrizeDefinitionEO,
				salesmanEO,
				null,
				null,
				userEO,
				aPrizeImportData.getPrizeAcceptedAt(),
				aPrizeImportData.getPrizeCountUser());
	}

	private String generatePrizeDefinitionCode(
			BCcDepartmentEO aDepartmentEO,
			String aPrizeName,
			Integer aYear,
			BCnPrizeType aPrizeType) {

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();

		BCnDepartment department = aDepartmentEO.getDepartment();
		String shortName = StringUtils.replace(StringUtils.trim(aPrizeName), " ", "");
		shortName = StringUtils.substring(shortName, 0, 15);

		String prizeCodeBase = department.getItemCode() + "_" + aPrizeType.getItemCode() + "_" + aYear + "_" + shortName;
		String prizeCode = prizeCodeBase;
		BCcPrizeDefinitionEO prizeDefinitionEO = prizeDAO.findPrizeDefinition(aDepartmentEO.getDepartmentId(), aYear, prizeCode);
		int counter = 0;

		while (prizeDefinitionEO != null) {
			counter++;
			prizeCode = prizeCodeBase + "_" + counter;
			prizeDefinitionEO = prizeDAO.findPrizeDefinition(aDepartmentEO.getDepartmentId(), aYear, prizeCode);
		}

		return prizeCode;

	}

	private static class BCcPrizeTaxationYear {

		private final Date startDate;
		private final Date endDate;

		/**
		 * @param aStartDate start date
		 * @param aEndDate end date
		 */
		BCcPrizeTaxationYear(Date aStartDate, Date aEndDate) {
			startDate = aStartDate;
			endDate = aEndDate;
		}

		/**
		 * @return the startDate
		 */
		public Date getStartDate() {
			return startDate;
		}

		/**
		 * @return the endDate
		 */
		public Date getEndDate() {
			return endDate;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcPrizeTaxationYear that = (BCcPrizeTaxationYear) aO;
			return Objects.equals(startDate, that.startDate) && Objects.equals(endDate, that.endDate);
		}

		@Override
		public int hashCode() {
			return Objects.hash(startDate, endDate);
		}
	}
}
