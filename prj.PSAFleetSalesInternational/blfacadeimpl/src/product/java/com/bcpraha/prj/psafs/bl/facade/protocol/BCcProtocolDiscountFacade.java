package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelIdent;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelOptionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelVersionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCcgdDiscountTypeCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiDiscountTypeCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCcgdProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService.BCiProtocolCarModelDataId;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService.BCiProtocolPeriod;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCiFinancialApprovalTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.carmodel.BCiCarModelOptionAssignmentTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.carmodel.BCiCarModelVersionAssignmentTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCcProtocolBaseConditionTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.discount.BCcProtocolDiscountTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.profitability.BCcProfitabilityStudyTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.profitability.BCiProfitabilityStudyTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCcgdProtocolCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCcgdProtocolCarModelModificationInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCcgdProtocolCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCcgdProtocolCarModelStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCcgdProtocolCarModelTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCcgdProtocolCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCcgdProtocolDiscountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolDiscountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCigdProtocolCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelRemovalType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelSelectionType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCcgdProfitabilityStudyCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcProtocolDiscountFacade}
 * </p>
 * <p>
 * Description: protocol discount facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:01 AM
 */
@Service
public class BCcProtocolDiscountFacade extends BCcCommonFacade implements BCiProtocolDiscountFacade {

	private static final String PROTOCOL_ID_PARAM_NAME = "aProtocolId";
	private static final String PROTOCOL_CAR_MODEL_ID_PARAM_NAME = "aProtocolCarModelId";

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiProfitabilityStudyTOResolver profitabilityStudyTOResolver;

	@Autowired
	private BCiFinancialApprovalTOResolver financialApprovalTOResolver;

	@Autowired
	private BCcProtocolDiscountTOHelper protocolDiscountTOHelper;

	@Autowired
	private BCcProfitabilityStudyTOHelper profitabilityStudyTOHelper;

	@Autowired
	private BCcProtocolBaseConditionTOHelper protocolBaseConditionTOHelper;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiCarModelTOResolver carModelTOResolver;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiCarModelOptionAssignmentTOResolver carModelOptionAssignmentTOResolver;

	@Autowired
	private BCiCarModelVersionAssignmentTOResolver carModelVersionAssignmentTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_DISCOUNT_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolDiscountDataOTO getProtocolDiscountData(BCcDataId aProtocolId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCnPermissionLevel protocolCarModelValidityFieldPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelValidityFieldPermissionLevel(
				sessionUser,
				aProtocolId);

		Date defaultReferenceDate = resolveProtocolCarModelDefaultReferenceDate(protocolEO, protocolCarModelValidityFieldPermissionLevel);
		Date filterReferenceDate = resolveProtocolCarModelFilterReferenceDate(protocolCarModelValidityFieldPermissionLevel);
		Date minimalReferenceDate = resolveProtocolCarModelMinimalReferenceDate(protocolEO, protocolCarModelValidityFieldPermissionLevel);
		Date maximalReferenceDate = resolveProtocolCarModelMaximalReferenceDate(protocolEO, protocolCarModelValidityFieldPermissionLevel);

		List<BCiKeyValueOTO<Date, String>> protocolPeriodList = resolveAvailableProtocolPeriodList(
				sessionUser,
				protocolEO,
				filterReferenceDate);

		BCiProfitabilityStudyDataOTO profitabilityStudyDataOTO = profitabilityStudyTOResolver.getProfitabilityStudyData(
				sessionUser,
				protocolEO,
				false);

		BCnPermissionLevel protocolDiscountDataModificationPermissionLevel = protocolSecurityResolver.resolveProtocolDiscountDataModificationPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolRequestCreationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCreationPermissionLevel(
				sessionUser,
				aProtocolId);

		BCiProtocolDiscountDataOTO protocolDiscountDataOTO = protocolDiscountTOHelper.fillProtocolDiscountDataOTO(
				new BCcgdProtocolDiscountDataOTO(),
				protocolEO,
				defaultReferenceDate,
				minimalReferenceDate,
				maximalReferenceDate,
				protocolPeriodList,
				profitabilityStudyDataOTO,
				protocolDiscountDataModificationPermissionLevel,
				protocolRequestCreationPermissionLevel,
				protocolCarModelValidityFieldPermissionLevel);

		return protocolDiscountDataOTO;
	}

	private Date resolveProtocolCarModelDefaultReferenceDate(
			BCcProtocolEO aProtocolEO,
			BCnPermissionLevel aProtocolCarModelValidityFieldPermissionLevel) {
		Date defaultReferenceDate = BCsDateTimeUtils.resolveStartOfDay(
				BCsDateTimeUtils.createCurrentDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		if (BCnPermissionLevel.ENABLED.equals(aProtocolCarModelValidityFieldPermissionLevel)) {
			if (defaultReferenceDate.after(aProtocolEO.getValidUntil())) {
				defaultReferenceDate = aProtocolEO.getValidUntil();
			}
			else if (defaultReferenceDate.before(aProtocolEO.getValidSince())) {
				defaultReferenceDate = null;
			}
		}

		return defaultReferenceDate;
	}

	private Date resolveProtocolCarModelFilterReferenceDate(BCnPermissionLevel aProtocolCarModelValidityFieldPermissionLevel) {

		if (BCnPermissionLevel.ENABLED.equals(aProtocolCarModelValidityFieldPermissionLevel)) {
			return null;
		}
		else {
			Date filterReferenceDate = BCsDateTimeUtils.resolveStartOfDay(
					BCsDateTimeUtils.createCurrentDate(),
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());
			return filterReferenceDate;
		}
	}

	private Date resolveProtocolCarModelMinimalReferenceDate(
			BCcProtocolEO aProtocolEO,
			BCnPermissionLevel aProtocolCarModelValidityFieldPermissionLevel) {
		if (BCnPermissionLevel.ENABLED.equals(aProtocolCarModelValidityFieldPermissionLevel)) {
			return aProtocolEO.getValidSince();
		}
		else {
			Date minimalReferenceDate = BCsDateTimeUtils.resolveStartOfDay(
					BCsDateTimeUtils.createCurrentDate(),
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());

			return minimalReferenceDate;
		}
	}

	private Date resolveProtocolCarModelMaximalReferenceDate(
			BCcProtocolEO aProtocolEO,
			BCnPermissionLevel aProtocolCarModelValidityFieldPermissionLevel) {
		if (BCnPermissionLevel.ENABLED.equals(aProtocolCarModelValidityFieldPermissionLevel)) {
			return aProtocolEO.getValidUntil();
		}
		else {
			Date maximalReferenceDate = BCsDateTimeUtils.resolveEndOfDay(
					BCsDateTimeUtils.createCurrentDate(),
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());

			return maximalReferenceDate;
		}
	}

	private List<BCiKeyValueOTO<Date, String>> resolveAvailableProtocolPeriodList(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			Date aReferenceDate) {
		TimeZone timeZone = aSessionUser.getCurrentTimeZone();
		Locale locale = aSessionUser.getCurrentLocale();

		List<BCiProtocolPeriod> protocolPeriodList = protocolCoreService.getProtocolPeriodList(aProtocolEO.getProtocolId());

		List<BCiKeyValueOTO<Date, String>> availableProtocolPeriodList = protocolPeriodList.stream()
				.filter(e -> BCsCommonUtils.resolveIsInDateRange(BCcDateRange.of(e.getValidSince(), e.getValidUntil()), aReferenceDate))
				.map(protocolPeriod -> {

					String formattedSince = BCsCommonUtils.formatShortDate(protocolPeriod.getValidSince(), timeZone, locale);
					String formattedUntil = BCsCommonUtils.formatShortDate(protocolPeriod.getValidUntil(), timeZone, locale);
					String periodName = BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOL_FACADE_PROTOCOLPERIODNAME, formattedSince, formattedSince, formattedUntil);

					BCiKeyValueOTO<Date, String> keyValueOTO = protocolDiscountTOHelper.fillKeyValueOTO(
							new BCcgdKeyValueOTO<>(),
							protocolPeriod.getValidSince(),
							periodName);
					return keyValueOTO;
				})
				.collect(Collectors.toList());

		return availableProtocolPeriodList;
	}

	/* Protocol car model */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_DISCOUNT_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolCarModelBrowseViewOTO getProtocolCarModelBrowseView(
			BCcDataId aProtocolId,
			Date aReferenceDate,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateProtocolCarModelListTransaction(sessionUser, aTransactionId, aProtocolId);
		Date referenceDate = validateAndResolveProtocolCarModelReferenceDate(sessionUser, aProtocolId, aReferenceDate, aTransactionId);

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		List<BCiProtocolCarModelFlatItemOTO> protocolCarModelFlatItemList = protocolDAO.getProtocolCarModelItemList(
				aProtocolId,
				referenceDate,
				aTransactionId,
				aDataFilter);
		Long protocolCarModelCount = protocolDAO.getProtocolCarModelItemCount(aProtocolId, referenceDate, aTransactionId, aDataFilter);

		List<BCiProtocolCarModelItemOTO> protocolCarModelItemList = protocolCarModelFlatItemList.stream()
				.map(item -> convertProtocolCarModelItem(sessionUser, protocolEO, aTransactionId, item))
				.collect(Collectors.toList());

		BCiProtocolCarModelModificationInfoOTO protocolCarModelModificationInfoOTO;
		BCcProtocolBaseConditionEO protocolBaseConditionEO;
		if (aTransactionId == null) {
			protocolCarModelModificationInfoOTO = null;

			protocolBaseConditionEO = protocolEO.getProtocolBaseCondition();
		}
		else {
			BCcProtocolTransactionEO protocolTransactionEO = protocolDAO.getProtocolTransaction(aProtocolId, aTransactionId);

			protocolCarModelModificationInfoOTO = protocolDiscountTOHelper.fillProtocolCarModelModificationInfoOTO(
					new BCcgdProtocolCarModelModificationInfoOTO(),
					protocolTransactionEO);

			protocolBaseConditionEO = protocolTransactionEO.getProtocolBaseCondition();
		}

		BCnProtocolCarModelSelectionType protocolCarModelSelectionType = protocolTOResolver.resolveProtocolCarModelSelectionType(
				protocolBaseConditionEO);
		BCnCarModelDefinitionType carModelDefinitionType = BCnCarModelDefinitionType.resolveCarModelDefinitionType(protocolEO.getMarketMandant().getMandant().getMandant());

		BCnPermissionLevel carModelAddingPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelAddingPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel carModelListAddingPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelListAddingPermissionLevel(
				sessionUser,
				aProtocolId);

		BCnPermissionLevel carModelCreationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelCreationPermissionLevel(
				sessionUser,
				aProtocolId);

		BCiProtocolCarModelBrowseViewOTO protocolCarModelBrowseViewOTO = protocolDiscountTOHelper.fillProtocolCarModelBrowseViewOTO(
				new BCcgdProtocolCarModelBrowseViewOTO(),
				protocolCarModelItemList,
				protocolCarModelCount,
				protocolCarModelModificationInfoOTO,
				protocolCarModelSelectionType,
				carModelDefinitionType,
				BCnPermissionLevel.ENABLED,
				carModelAddingPermissionLevel,
				carModelListAddingPermissionLevel,
				carModelCreationPermissionLevel);
		return protocolCarModelBrowseViewOTO;
	}

	private BCiProtocolCarModelItemOTO convertProtocolCarModelItem(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCcDataId aTransactionId,
			BCiProtocolCarModelFlatItemOTO aProtocolCarModelFlatItemOTO) {

		BCcDataId protocolCarModelId = protocolCoreService.encodeProtocolCarModelDataId(
				aProtocolCarModelFlatItemOTO.getProtocolCarModelId(),
				aProtocolCarModelFlatItemOTO.getProtocolCarModelTransactionId());

		BCnPermissionLevel carCountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelCarCountModificationPermissionLevel(
				aSessionUser,
				protocolCarModelId);

		BCiIntegerCellValueOTO carCountOTO = protocolDiscountTOHelper.fillIntegerCellValueOTO(
				new BCcgdIntegerCellValueOTO(),
				aProtocolCarModelFlatItemOTO.getCarCount(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolCarModelFlatItemOTO.getOriginalCarCount(),
						aProtocolCarModelFlatItemOTO.getModifiedCarCount()),
				BCsCommonConsts.MINIMAL_PROTOCOL_CAR_COUNT,
				null,
				aProtocolCarModelFlatItemOTO.getCarCountChangeDate(),
				carCountModificationPermissionLevel);

		BCnPermissionLevel discountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelDiscountModificationPermissionLevel(
				aSessionUser,
				protocolCarModelId,
				aTransactionId);
		BCiBigDecimalCellValueOTO discountOTO = protocolDiscountTOHelper.fillBigDecimalCellValueOTO(
				new BCcgdBigDecimalCellValueOTO(),
				aProtocolCarModelFlatItemOTO.getDiscount(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolCarModelFlatItemOTO.getOriginalDiscount(),
						aProtocolCarModelFlatItemOTO.getModifiedDiscount()),
				BCsCommonConsts.MINIMAL_DECIMAL_PROTOCOL_DISCOUNT,
				BCsCommonConsts.MAXIMAL_DECIMAL_PROTOCOL_DISCOUNT,
				aProtocolCarModelFlatItemOTO.getDiscountChangeDate(),
				discountModificationPermissionLevel);

		BCnPermissionLevel discountTypeModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelDiscountTypeModificationPermissionLevel(
				aSessionUser,
				protocolCarModelId,
				aTransactionId);
		BCiDiscountTypeCellValueOTO discountTypeOTO = protocolDiscountTOHelper.fillDiscountTypeCellValueOTO(
				new BCcgdDiscountTypeCellValueOTO(),
				aProtocolCarModelFlatItemOTO.getDiscountType(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolCarModelFlatItemOTO.getOriginalDiscountType(),
						aProtocolCarModelFlatItemOTO.getModifiedDiscountType()),
				aProtocolCarModelFlatItemOTO.getDiscountTypeChangeDate(),
				discountTypeModificationPermissionLevel);

		BCnPermissionLevel dealerRestMarginModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelDealerRestMarginModificationPermissionLevel(
				aSessionUser,
				protocolCarModelId,
				aTransactionId);
		BCiBigDecimalCellValueOTO dealerRestMarginOTO = protocolDiscountTOHelper.fillBigDecimalCellValueOTO(
				new BCcgdBigDecimalCellValueOTO(),
				aProtocolCarModelFlatItemOTO.getDealerRestMargin(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolCarModelFlatItemOTO.getOriginalDealerRestMargin(),
						aProtocolCarModelFlatItemOTO.getModifiedDealerRestMargin()),
				BCsCommonConsts.MINIMAL_DECIMAL_PROTOCOL_DEALER_REST_MARGIN,
				BCsCommonConsts.MAXIMAL_DECIMAL_PROTOCOL_DEALER_REST_MARGIN,
				aProtocolCarModelFlatItemOTO.getDealerRestMarginChangeDate(),
				dealerRestMarginModificationPermissionLevel);

		BCnPermissionLevel dealerRestMarginAmountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelDealerRestMarginAmountModificationPermissionLevel(
				aSessionUser,
				protocolCarModelId,
				aTransactionId);
		BCiBigDecimalCellValueOTO dealerRestMarginAmountOTO = protocolDiscountTOHelper.fillBigDecimalCellValueOTO(
				new BCcgdBigDecimalCellValueOTO(),
				aProtocolCarModelFlatItemOTO.getDealerRestMarginAmount(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolCarModelFlatItemOTO.getOriginalDealerRestMarginAmount(),
						aProtocolCarModelFlatItemOTO.getModifiedDealerRestMarginAmount()),
				BCsCommonConsts.MINIMAL_DECIMAL_PROTOCOL_DEALER_REST_MARGIN_AMOUNT,
				null,
				aProtocolCarModelFlatItemOTO.getDealerRestMarginAmountChangeDate(),
				dealerRestMarginAmountModificationPermissionLevel);

		BCnPermissionLevel carModelCommentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelCarModelCommentModificationPermissionLevel(
				aSessionUser,
				protocolCarModelId);

		BCiStringCellValueOTO carModelCommentOTO = protocolDiscountTOHelper.fillStringCellValueOTO(
				new BCcgdStringCellValueOTO(),
				aProtocolCarModelFlatItemOTO.getCarModelComment(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolCarModelFlatItemOTO.getOriginalCarModelComment(),
						aProtocolCarModelFlatItemOTO.getModifiedCarModelComment()),
				aProtocolCarModelFlatItemOTO.getCarModelCommentChangeDate(),
				carModelCommentModificationPermissionLevel);

		BCnPermissionLevel premiumCommentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelPremiumCommentModificationPermissionLevel(
				aSessionUser,
				protocolCarModelId);

		BCiStringCellValueOTO premiumCommentOTO = protocolDiscountTOHelper.fillStringCellValueOTO(
				new BCcgdStringCellValueOTO(),
				aProtocolCarModelFlatItemOTO.getPremiumComment(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolCarModelFlatItemOTO.getOriginalPremiumComment(),
						aProtocolCarModelFlatItemOTO.getModifiedPremiumComment()),
				aProtocolCarModelFlatItemOTO.getPremiumCommentChangeDate(),
				premiumCommentModificationPermissionLevel);

		BCnPermissionLevel carModelViewingPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelViewingPermissionLevel(
				aSessionUser,
				protocolCarModelId);
		BCnPermissionLevel carModelModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelModificationPermissionLevel(
				aSessionUser,
				protocolCarModelId);
		BCnPermissionLevel carModelDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelRemovingPermissionLevel(
				aSessionUser,
				protocolCarModelId);
		BCnPermissionLevel protocolCarModelVersionAssignmentDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelVersionAssignmentDataViewingPermissionLevel(
				aSessionUser,
				protocolCarModelId);
		BCnPermissionLevel protocolCarModelVersionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelVersionAssignmentModificationPermissionLevel(
				aSessionUser,
				protocolCarModelId);
		BCnPermissionLevel protocolCarModelOptionAssignmentDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelOptionAssignmentDataViewingPermissionLevel(
				aSessionUser,
				protocolCarModelId);
		BCnPermissionLevel protocolCarModelOptionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelOptionAssignmentModificationPermissionLevel(
				aSessionUser,
				protocolCarModelId);
		BCnPermissionLevel protocolCarModelProfitabilityStudyDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelProfitabilityStudyDataViewingPermissionLevel(
				aSessionUser,
				protocolCarModelId);

		BCiProtocolCarModelItemOTO protocolCarModelItemOTO = protocolDiscountTOHelper.fillProtocolCarModelItemOTO(
				new BCcgdProtocolCarModelItemOTO(),
				protocolCarModelId,
				aProtocolCarModelFlatItemOTO,
				carCountOTO,
				discountOTO,
				discountTypeOTO,
				dealerRestMarginOTO,
				dealerRestMarginAmountOTO,
				carModelCommentOTO,
				premiumCommentOTO,
				aProtocolEO.getMarket().getCurrency().getCurrencySymbol(),
				carModelViewingPermissionLevel,
				carModelModificationPermissionLevel,
				carModelDeletionPermissionLevel,
				protocolCarModelVersionAssignmentDataViewingPermissionLevel,
				protocolCarModelVersionAssignmentModificationPermissionLevel,
				protocolCarModelOptionAssignmentDataViewingPermissionLevel,
				protocolCarModelOptionAssignmentModificationPermissionLevel,
				protocolCarModelProfitabilityStudyDataViewingPermissionLevel);

		return protocolCarModelItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_DISCOUNT_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolCarModelGridConfiguration(
			BCcDataId aProtocolId,
			BCnProtocolCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(
				aGridConfiguration,
				null,
				resolveProtocolCarModelGridExcludedFieldNameSet(getSessionUser(), aProtocolId),
				null);

		return aGridConfiguration;
	}

	private Set<String> resolveProtocolCarModelGridExcludedFieldNameSet(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel profitabilityStudyDataViewingPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyDataViewingPermissionLevel(
				aSessionUser,
				aProtocolId,
				null,
				false);

		Set<String> fieldNameSet = new HashSet<>();
		if (BCnPermissionLevel.HIDDEN.equals(profitabilityStudyDataViewingPermissionLevel)) {
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.ESTIMATED_RBCV_PER_CAR);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.PROFITABILITY_STUDY_CAR_MODEL_EXISTS);
		}

		BCnPermissionLevel protocolCarModelInconsistencyFieldPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelInconsistencyFieldPermissionLevel(
				aSessionUser);
		if (BCnPermissionLevel.HIDDEN.equals(protocolCarModelInconsistencyFieldPermissionLevel)) {
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.IS_FLEET_SALES_INCONSISTENCY);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.IS_PROFLEETS_INCONSISTENCY);
		}

		BCnPermissionLevel protocolCarModelCarModelCommentFieldPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelCarModelCommentFieldPermissionLevel(
				aSessionUser);
		if (BCnPermissionLevel.HIDDEN.equals(protocolCarModelCarModelCommentFieldPermissionLevel)) {
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_MODEL_COMMENT);
		}

		BCnPermissionLevel protocolCarModelPremiumCommentFieldPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelPremiumCommentFieldPermissionLevel(
				aSessionUser);
		if (BCnPermissionLevel.HIDDEN.equals(protocolCarModelPremiumCommentFieldPermissionLevel)) {
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.PREMIUM_COMMENT);
		}

		fieldNameSet.add(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DISCOUNT_AMOUNT);

		return fieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_DISCOUNT_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public String getProtocolCarModelBrowseExportAsyncProcess(
			BCcDataId aProtocolId, Date aReferenceDate, BCcDataId aTransactionId, BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		validateProtocolCarModelListTransaction(sessionUser, aTransactionId, aProtocolId);
		Date referenceDate = validateAndResolveProtocolCarModelReferenceDate(sessionUser, aProtocolId, aReferenceDate, aTransactionId);

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolCarModelBrowseExport(
				aProtocolId,
				referenceDate,
				aTransactionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aProtocolId the identifier of the protocol
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createProtocolCarModelBrowseExport(
			BCcDataId aProtocolId,
			Date aReferenceDate,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolCarModelItemList(
						aProtocolId,
						aReferenceDate,
						aTransactionId,
						dataFilter)));

		return exportDocId;
	}

	private Date validateAndResolveProtocolCarModelReferenceDate(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			Date aReferenceDate,
			BCcDataId aTransactionId) {

		if (aTransactionId != null && aReferenceDate != null) {
			throw new IllegalArgumentException("The reference date filter is only allowed for read-only mode!");
		}

		BCnPermissionLevel protocolCarModelValidityFieldPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelValidityFieldPermissionLevel(
				aSessionUser,
				aProtocolId);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		Date referenceDate;
		if (BCnPermissionLevel.ENABLED.equals(protocolCarModelValidityFieldPermissionLevel)) {
			referenceDate = aReferenceDate;
		}
		else {
			referenceDate = resolveProtocolCarModelDefaultReferenceDate(protocolEO, protocolCarModelValidityFieldPermissionLevel);
		}

		if (referenceDate == null) {
			return null;
		}

		Date minimalReferenceDate = resolveProtocolCarModelMinimalReferenceDate(protocolEO, protocolCarModelValidityFieldPermissionLevel);
		Date maximalReferenceDate = resolveProtocolCarModelMaximalReferenceDate(protocolEO, protocolCarModelValidityFieldPermissionLevel);

		if (!BCsCommonUtils.resolveIsInDateRange(BCcDateRange.of(minimalReferenceDate, maximalReferenceDate), referenceDate)) {
			throw new IllegalArgumentException("The reference date [" + referenceDate + "] is out of bounds!");
		}

		return referenceDate;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_DISCOUNT_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolCarModelStartTransactionResultOTO startProtocolCarModelTransaction(BCcDataId aProtocolId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcTransactionEO transactionEO = createTransaction(
				sessionUser,
				BCnTransactionContext.PROTOCOL_CAR_MODEL_LIST,
				null,
				aProtocolId);

		protocolCoreService.initializeProtocolCarModelTransaction(aProtocolId, transactionEO.getTransactionId(), false);

		protocolDAO.flush();

		BCcProtocolTransactionEO protocolTransactionEO = protocolDAO.getProtocolTransaction(aProtocolId, transactionEO.getTransactionId());

		BCiProtocolCarModelModificationInfoOTO protocolCarModelModificationInfoOTO = protocolDiscountTOHelper.fillProtocolCarModelModificationInfoOTO(
				new BCcgdProtocolCarModelModificationInfoOTO(),
				protocolTransactionEO);

		BCiProtocolCarModelStartTransactionResultOTO startTransactionResultOTO = protocolDiscountTOHelper.fillProtocolCarModelStartTransactionResultOTO(
				new BCcgdProtocolCarModelStartTransactionResultOTO(),
				transactionEO,
				true,
				protocolCarModelModificationInfoOTO);

		return startTransactionResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_CAR_COUNT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelCarCount(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			Integer aCarCount,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = modifyProtocolCarModelCarModelValue(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aDataFilter,
				(aProtocolCarModelContext, aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> updateProtocolCarModelCount(
						aProtocolCarModelContext,
						aProtocolTransactionEO,
						aProtocolCarModelTransactionEO,
						aCarCount),
				null,
				true
		);

		return protocolCarModelModificationResultOTO;
	}

	private void updateProtocolCarModelCount(
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcProtocolTransactionEO aProtocolTransactionEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			Integer aNewCarCount) {

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolTransactionEO.getProtocolBaseCondition();

		BigDecimal discount = aProtocolCarModelTransactionEO.getDiscount();
		BigDecimal dealerRestMargin = aProtocolCarModelTransactionEO.getDealerRestMargin();
		BigDecimal dealerRestMarginAmount = aProtocolCarModelTransactionEO.getDealerRestMarginAmount();

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO;
		if (aProtocolCarModelTransactionEO.getProtocolBaseConditionCarModel() != null) {
			protocolBaseConditionCarModelEO = aProtocolCarModelTransactionEO.getProtocolBaseConditionCarModel();
		}
		else if (aProtocolCarModelTransactionEO.getProtocolCarModel() != null) {
			protocolBaseConditionCarModelEO = aProtocolCarModelTransactionEO.getProtocolCarModel().getProtocolBaseConditionCarModel();
		}
		else {
			protocolBaseConditionCarModelEO = null;
		}

		if (aNewCarCount == null || aNewCarCount <= 0) {
			boolean carCountRequired = protocolBaseConditionEO.getProtocolType().isCarCountRequired();
			if (carCountRequired) {
				discount = null;
				dealerRestMargin = null;
				dealerRestMarginAmount = null;
			}
		}
		else {
			if (discount == null) {
				if (protocolBaseConditionCarModelEO != null) {
					discount = protocolBaseConditionCarModelEO.getDefaultDiscount();
					dealerRestMargin = protocolBaseConditionCarModelEO.getDefaultDealerRestMargin();
					dealerRestMarginAmount = protocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount();
				}
				if (discount == null) {
					dealerRestMargin = null;
					dealerRestMarginAmount = null;
				}
			}
		}

		Integer oldCarCount = aProtocolCarModelTransactionEO.getCarCount();

		aProtocolCarModelTransactionEO.setCarCount(aNewCarCount);
		aProtocolCarModelTransactionEO.setDiscount(discount);
		aProtocolCarModelTransactionEO.setDealerRestMargin(dealerRestMargin);
		aProtocolCarModelTransactionEO.setDealerRestMarginAmount(dealerRestMarginAmount);

		if (!Objects.equals(oldCarCount, aNewCarCount)) {
			updateCarModelVersionsCount(
					aProtocolCarModelContext,
					aProtocolCarModelTransactionEO,
					protocolBaseConditionCarModelEO != null ? protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId() : null,
					aNewCarCount,
					false);
		}
	}

	private void updateCarModelVersionsCount(
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcDataId aProtocolBaseConditionCarModelId,
			Integer aCarCount,
			boolean aForceUpdate) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		Map<BCcDataId, BCcProtocolCarModelVersionEffectiveData> protocolCarModelVersionEffectiveDataMap = resolveProtocolCarModelVersionEffectiveDataMap(
				aProtocolCarModelTransactionEO.getTransaction().getTransactionId(),
				aProtocolCarModelContext.getProtocolCarModelId(),
				aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId(),
				aProtocolCarModelTransactionEO.getProtocolCarModel());

		carModelVersionAssignmentTOResolver.updateCarModelVersionsCarCount(
				aCarCount,
				aForceUpdate,
				protocolCarModelVersionEffectiveDataMap.values(),
				() -> {
					if (aProtocolBaseConditionCarModelId == null) {
						return null;
					}
					BCcDataId carModelVersionId = protocolCoreService.resolveDefaultCarModelVersion(aProtocolBaseConditionCarModelId);
					if (carModelVersionId == null) {
						return null;
					}

					BCcProtocolCarModelVersionEffectiveData protocolCarModelVersionEffectiveData = protocolCarModelVersionEffectiveDataMap.get(
							carModelVersionId);
					if (protocolCarModelVersionEffectiveData != null) {
						return protocolCarModelVersionEffectiveData;
					}

					BCcCarModelVersionEO carModelVersionEO = carModelDAO.getCarModelVersion(carModelVersionId, LockMode.NONE);
					return new BCcProtocolCarModelVersionEffectiveData(carModelVersionEO);
				},
				(aProtocolCarModelVersionEffectiveData, aCarModelVersionCount) -> updateProtocolCarModelVersionCarCount(
						aProtocolCarModelContext,
						aProtocolCarModelTransactionEO.getTransaction().getTransactionId(),
						aProtocolCarModelVersionEffectiveData,
						aCarModelVersionCount));

	}

	private void updateProtocolCarModelDiscount(
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BigDecimal aNewDiscount) {

		BigDecimal dealerRestMargin = aProtocolCarModelTransactionEO.getDealerRestMargin();
		BigDecimal dealerRestMarginAmount = aProtocolCarModelTransactionEO.getDealerRestMarginAmount();
		if (aNewDiscount == null) {
			dealerRestMargin = null;
			dealerRestMarginAmount = null;
		}
		else {
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO;
			if (aProtocolCarModelTransactionEO.getProtocolBaseConditionCarModel() != null) {
				protocolBaseConditionCarModelEO = aProtocolCarModelTransactionEO.getProtocolBaseConditionCarModel();
			}
			else if (aProtocolCarModelTransactionEO.getProtocolCarModel() != null) {
				protocolBaseConditionCarModelEO = aProtocolCarModelTransactionEO.getProtocolCarModel().getProtocolBaseConditionCarModel();
			}
			else {
				protocolBaseConditionCarModelEO = null;
			}
			if (dealerRestMargin == null && dealerRestMarginAmount == null) {
				if (protocolBaseConditionCarModelEO != null) {
					if (protocolBaseConditionCarModelEO.getDefaultDealerRestMargin() != null
							|| protocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount() != null) {
						dealerRestMargin = protocolBaseConditionCarModelEO.getDefaultDealerRestMargin();
						dealerRestMarginAmount = protocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount();
					}
				}
			}
		}

		aProtocolCarModelTransactionEO.setDiscount(aNewDiscount);
		aProtocolCarModelTransactionEO.setDealerRestMargin(dealerRestMargin);
		aProtocolCarModelTransactionEO.setDealerRestMarginAmount(dealerRestMarginAmount);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelDiscount(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BigDecimal aDiscount,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel protocolCarModelDiscountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelDiscountModificationPermissionLevel(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(protocolCarModelDiscountModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify discount!");
		}

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = modifyProtocolCarModelCarModelValue(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aDataFilter,
				(aProtocolCarModelContext, aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> updateProtocolCarModelDiscount(
						aProtocolCarModelTransactionEO,
						aDiscount),
				(aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> {
					List<String> messageList = new ArrayList<>();
					boolean isValid = protocolCoreService.validateProtocolCarModelDiscount(
							sessionUser,
							aProtocolTransactionEO.getProtocolId(),
							aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId(),
							aDiscount, messageList);
					if (isValid) {
						return null;
					}

					BCiMessageOTO messageOTO = protocolDiscountTOHelper.fillMessageOTO(
							new BCcgdMessageOTO(),
							BCnMessageType.WARNING,
							String.join("<br>", messageList));
					return messageOTO;
				},
				true);

		return protocolCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelDiscountType(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCnDiscountType aDiscountType,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel protocolCarModelDiscountTypeModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelDiscountTypeModificationPermissionLevel(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(protocolCarModelDiscountTypeModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify discount type!");
		}

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = modifyProtocolCarModelCarModelValue(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aDataFilter,
				(aProtocolCarModelContext, aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> aProtocolCarModelTransactionEO.setDiscountType(
						aDiscountType),
				null,
				true);

		return protocolCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelDealerRestMargin(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BigDecimal aDealerRestMargin,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel protocolCarModelDealerRestMarginModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelDealerRestMarginModificationPermissionLevel(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(protocolCarModelDealerRestMarginModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify dealer rest margin!");
		}

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = modifyProtocolCarModelCarModelValue(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aDataFilter,
				(aProtocolCarModelContext, aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> updateProtocolCarModelDealerRestMarginValues(
						aProtocolCarModelTransactionEO,
						aDealerRestMargin,
						null),
				null,
				true);

		return protocolCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelDealerRestMarginAmount(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BigDecimal aDealerRestMarginAmount,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel protocolCarModelDealerRestMarginAmountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelDealerRestMarginAmountModificationPermissionLevel(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(protocolCarModelDealerRestMarginAmountModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify dealer rest margin amount!");
		}

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = modifyProtocolCarModelCarModelValue(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aDataFilter,
				(aProtocolCarModelContext, aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> updateProtocolCarModelDealerRestMarginValues(
						aProtocolCarModelTransactionEO,
						null,
						aDealerRestMarginAmount),
				null,
				true);

		return protocolCarModelModificationResultOTO;
	}

	private void updateProtocolCarModelDealerRestMarginValues(
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BigDecimal aDealerRestMargin,
			BigDecimal aDealerRestMarginAmount) {

		if (aDealerRestMargin != null && aDealerRestMarginAmount != null) {
			throw new IllegalArgumentException("Only one dealer rest margin value can be defined!");
		}

		BigDecimal dealerRestMargin;
		BigDecimal dealerRestMarginAmount;
		if (aDealerRestMargin != null) {
			dealerRestMargin = aDealerRestMargin;
			dealerRestMarginAmount = null;
		}
		else if (aDealerRestMarginAmount != null) {
			dealerRestMargin = null;
			dealerRestMarginAmount = aDealerRestMarginAmount;
		}
		else {
			dealerRestMargin = null;
			dealerRestMarginAmount = null;
		}

		aProtocolCarModelTransactionEO.setDealerRestMargin(dealerRestMargin);
		aProtocolCarModelTransactionEO.setDealerRestMarginAmount(dealerRestMarginAmount);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_CAR_MODEL_COMMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelCarModelComment(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			String aCarModelComment,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = modifyProtocolCarModelCarModelValue(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aDataFilter,
				(aProtocolCarModelContext, aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> aProtocolCarModelTransactionEO.setCarModelComment(
						aCarModelComment),
				null,
				false);

		return protocolCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_PREMIUM_COMMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelPremiumComment(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			String aPremiumComment,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = modifyProtocolCarModelCarModelValue(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aDataFilter,
				(aProtocolCarModelContext, aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> aProtocolCarModelTransactionEO.setPremiumComment(
						aPremiumComment),
				null,
				false);

		return protocolCarModelModificationResultOTO;
	}

	private BCigdProtocolCarModelModificationResultOTO modifyProtocolCarModelCarModelValue(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter,
			BCiProtocolCarModelValueConsumer aProtocolCarModelValueConsumer,
			BiFunction<BCcProtocolTransactionEO, BCcProtocolCarModelTransactionEO, BCiMessageOTO> aMessageResolver,
			boolean aSplitIfPossible) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);

		BCcProtocolCarModelEO protocolCarModelEO = protocolCarModelContext.getProtocolCarModel();
		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = protocolCarModelContext.getProtocolCarModelTransaction();
		BCcProtocolEO protocolEO = protocolCarModelContext.getProtocol();

		BCcDataId protocolId = protocolEO.getProtocolId();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateTransaction(aSessionUser, transactionEO, BCnTransactionContext.PROTOCOL_CAR_MODEL_LIST, null, protocolId);

		if (protocolCarModelTransactionEO != null) {
			validateProtocolCarModelTransaction(protocolCarModelTransactionEO, aTransactionId);
		}

		BCcProtocolTransactionEO protocolTransactionEO = protocolDAO.getProtocolTransaction(protocolId, aTransactionId);
		validateTransactionOptimisticLocking(protocolEO, protocolTransactionEO.getOriginalChangeTimestamp());

		boolean splitPeriod = false;
		if (protocolCarModelEO == null) {
			splitPeriod = true;
		}
		else if (protocolCarModelEO.getValidSince().before(protocolTransactionEO.getValidSince())
				&& protocolCarModelEO.getValidUntil().after(protocolTransactionEO.getValidSince()) && aSplitIfPossible) {
			splitPeriod = true;
		}

		if (protocolCarModelTransactionEO == null) {

			Date validSince;
			Date validUntil;
			if (splitPeriod) {
				validSince = protocolTransactionEO.getValidSince();
				validUntil = protocolTransactionEO.getValidUntil();
			}
			else {
				validSince = protocolCarModelEO.getValidSince();
				validUntil = protocolCarModelEO.getValidUntil();
			}

			protocolCarModelTransactionEO = new BCcProtocolCarModelTransactionEO();
			fillProtocolCarModelTransactionEO(
					protocolCarModelTransactionEO,
					protocolCarModelEO,
					transactionEO,
					validSince,
					validUntil,
					aChangeTimestamp);

			protocolDAO.insertProtocolCarModelTransaction(protocolCarModelTransactionEO);
		}
		else if (splitPeriod) {
			protocolCarModelTransactionEO.setValidSince(protocolTransactionEO.getValidSince());
			protocolCarModelTransactionEO.setValidUntil(protocolTransactionEO.getValidUntil());
		}

		if (protocolCarModelTransactionEO.isDeleted()) {
			throw new IllegalStateException("It is not possible to modify deleted protocol car model transaction!");
		}

		aProtocolCarModelValueConsumer.accept(protocolCarModelContext, protocolTransactionEO, protocolCarModelTransactionEO);

		BCiMessageOTO messageOTO = null;
		if (aMessageResolver != null) {
			messageOTO = aMessageResolver.apply(protocolTransactionEO, protocolCarModelTransactionEO);
		}

		if (protocolCarModelEO != null) {
			validateTransactionOptimisticLocking(protocolCarModelEO, protocolCarModelTransactionEO.getOriginalChangeTimestamp());
		}

		protocolTransactionEO.setCurrentProfitabilityStudyValid(!aSplitIfPossible);
		protocolDAO.flush();

		BCigdProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = resolveProtocolCarModelModificationResult(
				aSessionUser,
				protocolCarModelEO == null ? null : protocolCarModelEO.getProtocolCarModelId(),
				protocolCarModelTransactionEO.getProtocolCarModelTransactionId(),
				protocolTransactionEO,
				transactionEO,
				messageOTO);

		return protocolCarModelModificationResultOTO;
	}

	private void fillProtocolCarModelTransactionEO(
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcTransactionEO aTransactionEO,
			Date aValidSince,
			Date aValidUntil,
			Long aChangeTimestamp) {

		aProtocolCarModelTransactionEO.setProtocol(null);
		aProtocolCarModelTransactionEO.setProtocolBaseConditionCarModel(null);
		aProtocolCarModelTransactionEO.setProtocolCarModel(aProtocolCarModelEO);
		aProtocolCarModelTransactionEO.setCarModelTransaction(null);
		aProtocolCarModelTransactionEO.setTransaction(aTransactionEO);
		aProtocolCarModelTransactionEO.setValidSince(aValidSince);
		aProtocolCarModelTransactionEO.setValidUntil(aValidUntil);
		aProtocolCarModelTransactionEO.setCarCount(aProtocolCarModelEO.getCarCount());
		aProtocolCarModelTransactionEO.setDiscount(aProtocolCarModelEO.getDiscount());
		aProtocolCarModelTransactionEO.setDiscountType(aProtocolCarModelEO.getDiscountType());
		aProtocolCarModelTransactionEO.setDealerRestMargin(aProtocolCarModelEO.getDealerRestMargin());
		aProtocolCarModelTransactionEO.setDealerRestMarginAmount(aProtocolCarModelEO.getDealerRestMarginAmount());
		aProtocolCarModelTransactionEO.setCarModelComment(aProtocolCarModelEO.getCarModelComment());
		aProtocolCarModelTransactionEO.setPremiumComment(aProtocolCarModelEO.getPremiumComment());
		aProtocolCarModelTransactionEO.setDeleted(false);
		aProtocolCarModelTransactionEO.setOriginalChangeTimestamp(aChangeTimestamp);
	}

	/**
	 * Resolves the car model modification result
	 *
	 * @param aProtocolCarModelId the protocol car model id
	 * @param aProtocolCarModelTransactionId the protocol car model transaction id
	 * @param aProtocolTransactionEO protocol transaction EO
	 * @param aTransactionEO the transaction EO
	 * @param aMessageOTO message OTO
	 * @return the car model modification result
	 */
	private BCigdProtocolCarModelModificationResultOTO resolveProtocolCarModelModificationResult(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			BCcProtocolTransactionEO aProtocolTransactionEO,
			BCcTransactionEO aTransactionEO,
			BCiMessageOTO aMessageOTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolCarModelItemOTO currentCarModelItemOTO = null;
		if (aProtocolCarModelId != null || aProtocolCarModelTransactionId != null) {
			BCiProtocolCarModelFlatItemOTO protocolCarModelItemOTO = protocolDAO.getProtocolCarModelItem(
					aProtocolCarModelId,
					aProtocolCarModelTransactionId,
					aTransactionEO.getTransactionId());

			currentCarModelItemOTO = convertProtocolCarModelItem(
					aSessionUser,
					aProtocolTransactionEO.getProtocol(),
					aTransactionEO.getTransactionId(),
					protocolCarModelItemOTO);
		}

		BCiProfitabilityStudyDataOTO profitabilityStudyDataOTO = profitabilityStudyTOResolver.getProfitabilityStudyData(
				aSessionUser,
				aProtocolTransactionEO.getProtocol(),
				!aProtocolTransactionEO.isCurrentProfitabilityStudyValid());

		BCigdProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO =
				protocolDiscountTOHelper.fillProtocolCarModelModificationResultOTO(
						new BCcgdProtocolCarModelModificationResultOTO(),
						profitabilityStudyDataOTO,
						currentCarModelItemOTO,
						aMessageOTO);
		return protocolCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_DISCOUNT_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolEO.class, idParamName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolCarModelTransactionResultOTO commitProtocolCarModelTransaction(BCcDataId aProtocolId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateTransaction(sessionUser, transactionEO, BCnTransactionContext.PROTOCOL_CAR_MODEL_LIST, null, aProtocolId);

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.PESSIMISTIC_WRITE);
		BCcProtocolTransactionEO protocolTransactionEO = protocolDAO.getProtocolTransaction(aProtocolId, aTransactionId);

		protocolEO.setChangeTimestamp(protocolTransactionEO.getOriginalChangeTimestamp());

		List<BCcProtocolCarModelTransactionEO> protocolCarModelTransactionList = protocolDAO.getProtocolCarModelTransactionList(
				aProtocolId,
				aTransactionId,
				null,
				null,
				null,
				null);

		Integer sortOrder = null;
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolTransactionEO.getProtocolBaseCondition();

		Set<BCcProtocolCarModelEO> deletedProtocolCarModelSet = new HashSet<>();

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		boolean isNewProtocol = protocolTransactionEO.isNewProtocol();
		boolean businessRelevantDataChanged = false;
		for (BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO : protocolCarModelTransactionList) {

			BCcProtocolCarModelEO protocolCarModelEO = protocolCarModelTransactionEO.getProtocolCarModel();

			if (protocolCarModelEO == null) {
				if (protocolCarModelTransactionEO.isDeleted()) {
					throw new IllegalStateException("The new protocol car model is marked for deletion!");
				}

				if (isNewProtocol) {
					/* Empty records are not stored */

					boolean empty = protocolCarModelTransactionEO.getCarCount() == null && protocolCarModelTransactionEO.getDiscount() == null
							&& StringUtils.isEmpty(protocolCarModelTransactionEO.getCarModelComment())
							&& StringUtils.isEmpty(protocolCarModelTransactionEO.getPremiumComment());
					if (empty) {
						continue;
					}
				}
				businessRelevantDataChanged = true;

				BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolCarModelTransactionEO.getProtocolBaseConditionCarModel();
				if (protocolBaseConditionCarModelEO == null) {

					BCcCarModelTransactionEO carModelTransactionEO = protocolCarModelTransactionEO.getCarModelTransaction();
					if (carModelTransactionEO == null) {
						throw new IllegalStateException("Car model transaction can not be null!");
					}

					if (protocolBaseConditionEO == null) {
						throw new IllegalStateException("Protocol base condition can not be null!");
					}

					BCcCarModelEO carModelEO = carModelTOResolver.createCarModel(sessionUser, carModelTransactionEO, true);

					protocolBaseConditionCarModelEO = protocolTOResolver.createCustomProtocolBaseConditionCarModel(
							protocolBaseConditionEO,
							carModelEO,
							protocolEO,
							sortOrder);
					sortOrder = protocolBaseConditionCarModelEO.getSortOrder() + 5;
				}

				protocolCarModelEO = createProtocolCarModel(
						protocolEO,
						protocolBaseConditionCarModelEO,
						protocolCarModelTransactionEO.getProtocolCarModelCode(),
						protocolCarModelTransactionEO);
			}
			else {
				if (protocolCarModelTransactionEO.isDeleted()) {
					businessRelevantDataChanged = true;

					protocolCarModelEO.setChangeTimestamp(protocolCarModelTransactionEO.getOriginalChangeTimestamp());

					deletedProtocolCarModelSet.add(protocolCarModelEO);
					continue;
				}

				if (BCsObjectUtils.objectsEqual(protocolCarModelEO.getValidSince(), protocolCarModelTransactionEO.getValidSince())
						&& (BCsObjectUtils.objectsEqual(protocolCarModelEO.getValidUntil(), protocolCarModelTransactionEO.getValidUntil())
						|| protocolCarModelTransactionEO.getValidUntil().before(protocolTransactionEO.getValidSince()))) {

					/* HPTASK simon.kohout 28.01.2022 15:33 add discount type comparison */
					if (!BCsObjectUtils.objectsEqual(protocolCarModelEO.getCarCount(), protocolCarModelTransactionEO.getCarCount())
							|| !BCsCommonUtils.bigDecimalsEqual(protocolCarModelEO.getDiscount(), protocolCarModelTransactionEO.getDiscount())
							|| !BCsCommonUtils.bigDecimalsEqual(
							protocolCarModelEO.getDealerRestMargin(),
							protocolCarModelTransactionEO.getDealerRestMargin())
							|| !BCsCommonUtils.bigDecimalsEqual(
							protocolCarModelEO.getDealerRestMarginAmount(),
							protocolCarModelTransactionEO.getDealerRestMarginAmount())) {
						businessRelevantDataChanged = true;
					}
					else {
						List<BCcProtocolCarModelVersionTransactionEO> protocolCarModelVersionTransactionList = protocolDAO.getProtocolCarModelVersionTransactionList(
								transactionEO.getTransactionId(),
								null,
								protocolCarModelTransactionEO.getProtocolCarModelTransactionId());
						if (!protocolCarModelVersionTransactionList.isEmpty()) {
							businessRelevantDataChanged = true;
						}
						else {
							Collection<BCcProtocolCarModelOptionTransactionEO> protocolCarModelOptionTransactionCollection = protocolDAO.getProtocolCarModelOptionTransactionList(
									transactionEO.getTransactionId(), null, protocolCarModelTransactionEO.getProtocolCarModelTransactionId());
							if (!protocolCarModelOptionTransactionCollection.isEmpty()) {
								businessRelevantDataChanged = true;
							}
						}
					}

					protocolCarModelEO.setChangeTimestamp(protocolCarModelTransactionEO.getOriginalChangeTimestamp());
					updateProtocolCarModel(protocolCarModelEO, protocolCarModelTransactionEO);
				}
				else {
					if (protocolCarModelEO.getValidSince().after(protocolCarModelTransactionEO.getValidSince())) {
						throw new IllegalArgumentException("The new period must be after the previous!");
					}
					businessRelevantDataChanged = true;

					Calendar calendar = BCsCalendarUtils.getCalendarInstance(
							sessionUser.getCurrentTimeZone(),
							sessionUser.getCurrentLocale());
					calendar.setTime(protocolCarModelTransactionEO.getValidSince());
					calendar.add(Calendar.DATE, -1);
					Date splitValidUntil = normalizeValidUntil(calendar.getTime());

					protocolCarModelEO.setValidUntil(splitValidUntil);
					protocolCarModelEO.setChangeTimestamp(protocolCarModelTransactionEO.getOriginalChangeTimestamp());

					BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveProtocolBaseConditionCarModel(
							sessionUser,
							protocolTransactionEO,
							protocolCarModelEO);

					String protocolCarModelCode = generateProtocolCarModelCode(protocolTransactionEO);

					protocolCarModelEO = createProtocolCarModel(
							protocolEO,
							protocolBaseConditionCarModelEO,
							protocolCarModelCode,
							protocolCarModelTransactionEO);
				}

				if (protocolCarModelTransactionEO.getCarModelTransaction() != null) {
					businessRelevantDataChanged = true;
					carModelTOResolver.modifyCarModel(sessionUser, protocolCarModelTransactionEO.getCarModelTransaction());
				}
			}

			validateProtocolCarModel(protocolCarModelEO);

			protocolCoreService.generateProtocolCarModelHistory(modificationContext, protocolCarModelEO.getProtocolCarModelId());

			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE,
					protocolCarModelEO.getProtocolCarModelId());
		}

		systemDAO.deleteTransaction(transactionEO);
		systemDAO.flush();

		if (!deletedProtocolCarModelSet.isEmpty()) {
			deleteProtocolCarModels(modificationContext, protocolEO.getProtocolId(), deletedProtocolCarModelSet);
			systemDAO.flush();
		}

		protocolCoreService.validateProtocolCarModels(protocolEO.getProtocolId());

		BCiMessageOTO messageOTO = null;
		if (businessRelevantDataChanged) {
			if (protocolEO.getCurrentProfitabilityStudy() != null) {
				messageOTO = profitabilityStudyTOResolver.getProfitabilityStudyInvalidationMessage(protocolEO.getCurrentProfitabilityStudy());
				protocolCoreService.invalidateCurrentProtocolProfitabilityStudy(sessionUser, modificationContext, protocolEO.getProtocolId());
			}
			else if (protocolEO.getCurrentFinancialApproval() != null) {
				messageOTO = financialApprovalTOResolver.getFinancialApprovalCancellationMessage(protocolEO.getCurrentFinancialApproval());
				protocolCoreService.invalidateCurrentProtocolFinancialApproval(modificationContext, protocolEO.getProtocolId(), null);
			}
		}

		BCiProtocolCarModelTransactionResultOTO protocolCarModelTransactionResultOTO = protocolDiscountTOHelper.fillProtocolCarModelTransactionResultOTO(
				new BCcgdProtocolCarModelTransactionResultOTO(), messageOTO);
		return protocolCarModelTransactionResultOTO;
	}

	private BCcProtocolCarModelEO createProtocolCarModel(
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			String aProtocolCarModelCode,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {

		BCcProtocolCarModelEO protocolCarModelEO = new BCcProtocolCarModelEO();
		protocolCarModelEO.setProtocol(aProtocolEO);
		protocolCarModelEO.setProtocolBaseConditionCarModel(aProtocolBaseConditionCarModelEO);
		protocolCarModelEO.setProtocolCarModelCode(aProtocolCarModelCode);
		protocolCarModelEO.setFleetSalesInconsistency(false);
		protocolCarModelEO.setProfleetsInconsistency(false);
		protocolCarModelEO.setDeleted(false);
		protocolCarModelEO.setDeletedInProtocolRequest(null);

		updateProtocolCarModel(protocolCarModelEO, aProtocolCarModelTransactionEO);

		return protocolCarModelEO;
	}

	private void updateProtocolCarModel(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		aProtocolCarModelEO.setProtocolBaseConditionReferenceDate(aProtocolCarModelTransactionEO.getValidSince());
		aProtocolCarModelEO.setValidSince(aProtocolCarModelTransactionEO.getValidSince());
		aProtocolCarModelEO.setValidUntil(aProtocolCarModelTransactionEO.getValidUntil());
		aProtocolCarModelEO.setCarCount(aProtocolCarModelTransactionEO.getCarCount());
		aProtocolCarModelEO.setDiscount(aProtocolCarModelTransactionEO.getDiscount());
		aProtocolCarModelEO.setDiscountType(aProtocolCarModelTransactionEO.getDiscountType());
		aProtocolCarModelEO.setDealerRestMargin(aProtocolCarModelTransactionEO.getDealerRestMargin());
		aProtocolCarModelEO.setDealerRestMarginAmount(aProtocolCarModelTransactionEO.getDealerRestMarginAmount());
		aProtocolCarModelEO.setCarModelComment(aProtocolCarModelTransactionEO.getCarModelComment());
		aProtocolCarModelEO.setPremiumComment(aProtocolCarModelTransactionEO.getPremiumComment());

		if (aProtocolCarModelEO.getProtocolCarModelId() == null) {
			protocolDAO.insertProtocolCarModel(aProtocolCarModelEO);
		}

		updateProtocolCarModelOption(aProtocolCarModelEO, aProtocolCarModelTransactionEO);
		updateProtocolCarModelVersion(aProtocolCarModelEO, aProtocolCarModelTransactionEO);
	}

	private void updateProtocolCarModelOption(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcTransactionEO transactionEO = aProtocolCarModelTransactionEO.getTransaction();

		Map<BCcExternalCarModelOptionEO, BCcProtocolCarModelOptionEO> protocolCarModelOptionMap = aProtocolCarModelEO.getProtocolCarModelOptionCollection().stream()
				.collect(Collectors.toMap(e -> e.getCarModelOption().getExternalCarModelOption(), e -> e));
		Collection<BCcProtocolCarModelOptionTransactionEO> protocolCarModelOptionTransactionCollection = protocolDAO.getProtocolCarModelOptionTransactionList(
				transactionEO.getTransactionId(), null, aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId());

		protocolCarModelOptionTransactionCollection.stream().filter(BCcProtocolCarModelOptionTransactionEO::isDeleted).forEach(
				aProtocolCarModelOptionTransactionEO -> {
					BCcCarModelOptionEO carModelOptionEO = resolveCarModelOption(aProtocolCarModelOptionTransactionEO);
					BCcProtocolCarModelOptionEO protocolCarModelOptionEO = protocolCarModelOptionMap.remove(carModelOptionEO.getExternalCarModelOption());
					if (protocolCarModelOptionEO != null) {
						protocolDAO.deleteProtocolCarModelOption(protocolCarModelOptionEO);
					}
				});

		protocolDAO.flush();

		protocolCarModelOptionTransactionCollection.stream().filter(e -> !e.isDeleted()).forEach(aProtocolCarModelOptionTransactionEO -> {
			BCcCarModelEO carModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
			BCcCarModelOptionEO carModelOptionEO = resolveCarModelOption(aProtocolCarModelOptionTransactionEO);

			BCcDataId recalculatedCarModelOptionId = carCoreService.resolveCarModelOption(
					carModelEO.getCarModelId(),
					carModelOptionEO.getCarModelOptionId());
			if (recalculatedCarModelOptionId == null) {
				throw new IllegalStateException("Invalid car model option ["
						+ carModelOptionEO.getExternalCarModelOption().getExternalCarModelOptionId() + "] for [" + carModelEO.getCarModelId() + "]!");
			}
			else if (!BCsObjectUtils.objectsEqual(carModelOptionEO.getCarModelOptionId(), recalculatedCarModelOptionId)) {
				carModelOptionEO = carModelDAO.getCarModelOption(recalculatedCarModelOptionId, LockMode.NONE);
			}

			BCcProtocolCarModelOptionEO protocolCarModelOptionEO = protocolCarModelOptionMap.remove(carModelOptionEO.getExternalCarModelOption());
			if (protocolCarModelOptionEO == null) {
				protocolCarModelOptionEO = new BCcProtocolCarModelOptionEO();
				protocolCarModelOptionEO.setProtocolCarModel(aProtocolCarModelEO);
				protocolCarModelOptionEO.setCarModelOption(carModelOptionEO);
				updateProtocolCarModelOption(protocolCarModelOptionEO, aProtocolCarModelOptionTransactionEO);
				protocolDAO.insertProtocolCarModelOption(protocolCarModelOptionEO);
			}
			else {
				protocolCarModelOptionEO.setChangeTimestamp(aProtocolCarModelOptionTransactionEO.getOriginalChangeTimestamp());
				protocolCarModelOptionEO.setCarModelOption(carModelOptionEO);
				updateProtocolCarModelOption(protocolCarModelOptionEO, aProtocolCarModelOptionTransactionEO);
			}
		});
	}

	private void updateProtocolCarModelVersion(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcTransactionEO transactionEO = aProtocolCarModelTransactionEO.getTransaction();

		Map<BCcExternalCarModelVersionEO, BCcProtocolCarModelVersionEO> protocolCarModelVersionMap = aProtocolCarModelEO.getProtocolCarModelVersionCollection().stream()
				.collect(Collectors.toMap(e -> e.getCarModelVersion().getExternalCarModelVersion(), e -> e));
		Collection<BCcProtocolCarModelVersionTransactionEO> protocolCarModelVersionTransactionCollection = protocolDAO.getProtocolCarModelVersionTransactionList(
				transactionEO.getTransactionId(), null, aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId());

		protocolCarModelVersionTransactionCollection.stream().filter(BCcProtocolCarModelVersionTransactionEO::isDeleted).forEach(
				aProtocolCarModelVersionTransactionEO -> {
					BCcCarModelVersionEO carModelVersionEO = resolveCarModelVersion(aProtocolCarModelVersionTransactionEO);
					BCcProtocolCarModelVersionEO protocolCarModelVersionEO = protocolCarModelVersionMap.remove(carModelVersionEO.getExternalCarModelVersion());
					if (protocolCarModelVersionEO != null) {
						protocolDAO.deleteProtocolCarModelVersion(protocolCarModelVersionEO);
					}
				});

		protocolDAO.flush();

		protocolCarModelVersionTransactionCollection.stream().filter(e -> !e.isDeleted()).forEach(aProtocolCarModelVersionTransactionEO -> {
			BCcCarModelEO carModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
			BCcCarModelVersionEO carModelVersionEO = resolveCarModelVersion(aProtocolCarModelVersionTransactionEO);

			BCcDataId recalculatedCarModelVersionId = carCoreService.resolveCarModelVersion(
					carModelEO.getCarModelId(),
					carModelVersionEO.getCarModelVersionId());
			if (recalculatedCarModelVersionId == null) {
				throw new IllegalStateException("Invalid car model option ["
						+ carModelVersionEO.getExternalCarModelVersion().getExternalCarModelVersionId() + "] for [" + carModelEO.getCarModelId()
						+ "]!");
			}
			else if (!BCsObjectUtils.objectsEqual(carModelVersionEO.getCarModelVersionId(), recalculatedCarModelVersionId)) {
				carModelVersionEO = carModelDAO.getCarModelVersion(recalculatedCarModelVersionId, LockMode.NONE);
			}

			BCcProtocolCarModelVersionEO protocolCarModelVersionEO = protocolCarModelVersionMap.remove(carModelVersionEO.getExternalCarModelVersion());
			if (protocolCarModelVersionEO == null) {
				protocolCarModelVersionEO = new BCcProtocolCarModelVersionEO();
				protocolCarModelVersionEO.setProtocolCarModel(aProtocolCarModelEO);
				protocolCarModelVersionEO.setCarModelVersion(carModelVersionEO);
				updateProtocolCarModelVersion(protocolCarModelVersionEO, aProtocolCarModelVersionTransactionEO);
				protocolDAO.insertProtocolCarModelVersion(protocolCarModelVersionEO);
			}
			else {
				protocolCarModelVersionEO.setChangeTimestamp(aProtocolCarModelVersionTransactionEO.getOriginalChangeTimestamp());
				protocolCarModelVersionEO.setCarModelVersion(carModelVersionEO);
				updateProtocolCarModelVersion(protocolCarModelVersionEO, aProtocolCarModelVersionTransactionEO);
			}
		});

	}

	private BCcCarModelOptionEO resolveCarModelOption(BCcProtocolCarModelOptionTransactionEO aProtocolCarModelOptionTransactionEO) {
		BCcCarModelOptionEO carModelOptionEO;
		if (aProtocolCarModelOptionTransactionEO.getProtocolCarModelOption() != null) {
			carModelOptionEO = aProtocolCarModelOptionTransactionEO.getProtocolCarModelOption().getCarModelOption();
		}
		else {
			carModelOptionEO = aProtocolCarModelOptionTransactionEO.getCarModelOption();
		}

		if (carModelOptionEO == null) {
			throw new IllegalStateException(
					"Car model option can not be null [" + aProtocolCarModelOptionTransactionEO.getProtocolCarModelOptionTransactionId() + "]");
		}
		return carModelOptionEO;
	}

	private void updateProtocolCarModelOption(
			BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO,
			BCcProtocolCarModelOptionTransactionEO aProtocolCarModelOptionTransactionEO) {

		aProtocolCarModelOptionEO.setSelected(aProtocolCarModelOptionTransactionEO.getSelected());
		aProtocolCarModelOptionEO.setDiscount(aProtocolCarModelOptionTransactionEO.getDiscount());
		aProtocolCarModelOptionEO.setDiscountAmount(aProtocolCarModelOptionTransactionEO.getDiscountAmount());
	}

	private BCcCarModelVersionEO resolveCarModelVersion(BCcProtocolCarModelVersionTransactionEO aProtocolCarModelVersionTransactionEO) {
		BCcCarModelVersionEO carModelVersionEO;
		if (aProtocolCarModelVersionTransactionEO.getProtocolCarModelVersion() != null) {
			carModelVersionEO = aProtocolCarModelVersionTransactionEO.getProtocolCarModelVersion().getCarModelVersion();
		}
		else {
			carModelVersionEO = aProtocolCarModelVersionTransactionEO.getCarModelVersion();
		}

		if (carModelVersionEO == null) {
			throw new IllegalStateException(
					"Car model version can not be null [" + aProtocolCarModelVersionTransactionEO.getProtocolCarModelVersionTransactionId() + "]");
		}
		return carModelVersionEO;
	}

	private void updateProtocolCarModelVersion(
			BCcProtocolCarModelVersionEO aProtocolCarModelVersionEO,
			BCcProtocolCarModelVersionTransactionEO aProtocolCarModelVersionTransactionEO) {

		aProtocolCarModelVersionEO.setSelected(aProtocolCarModelVersionTransactionEO.getSelected());
		aProtocolCarModelVersionEO.setCarCount(aProtocolCarModelVersionTransactionEO.getCarCount());
	}

	private BCcProtocolBaseConditionCarModelEO resolveProtocolBaseConditionCarModel(
			BCiSessionUser aSessionUser,
			BCcProtocolTransactionEO aProtocolTransactionEO,
			BCcProtocolCarModelEO aProtocolCarModelEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolTransactionEO.getProtocolBaseCondition();

		if (protocolBaseConditionEO == null) {
			throw new IllegalStateException("Protocol base condition can not be null!");
		}

		BCcDataId protocolCarModelBaseConditionId = protocolCoreService.findProtocolBaseConditionCarModel(
				protocolBaseConditionEO.getProtocolBaseConditionId(),
				aProtocolCarModelEO.getProtocolBaseConditionCarModel().getProtocolBaseConditionCarModelId(),
				aProtocolCarModelEO.getProtocol().getProtocolId());

		if (protocolCarModelBaseConditionId == null) {
			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROTOCOL_FACADE_NOFOLLOWUPMODEL,
					aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel().getCarModelName(),
					BCsCommonUtils.formatShortDate(
							aProtocolTransactionEO.getValidSince(),
							aSessionUser.getCurrentTimeZone(),
							aSessionUser.getCurrentLocale()),
					BCsCommonUtils.formatShortDate(
							aProtocolTransactionEO.getValidUntil(),
							aSessionUser.getCurrentTimeZone(),
							aSessionUser.getCurrentLocale()));
			throw localizableException(message, null, BCnMessageType.WARNING);
		}

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				protocolCarModelBaseConditionId,
				LockMode.NONE);

		return protocolBaseConditionCarModelEO;
	}

	private void deleteProtocolCarModels(
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolId,
			Set<BCcProtocolCarModelEO> aProtocolCarModelSet) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Set<BCcProtocolBaseConditionCarModelEO> customProtocolBaseConditionCarModelSet = new HashSet<>();

		for (BCcProtocolCarModelEO protocolCarModelEO : aProtocolCarModelSet) {
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel();
			if (protocolBaseConditionCarModelEO.getProtocol() != null) {
				customProtocolBaseConditionCarModelSet.add(protocolBaseConditionCarModelEO);
			}

			/* Delete pending transactions */
			List<BCcProtocolCarModelTransactionEO> protocolCarModelTransactionList = protocolDAO.getProtocolCarModelTransactionList(
					protocolCarModelEO.getProtocolCarModelId());
			for (BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO : protocolCarModelTransactionList) {
				protocolDAO.deleteProtocolCarModelTransaction(protocolCarModelTransactionEO);
			}
			List<BCcProtocolCarModelOptionTransactionEO> protocolCarModelOptionTransactionList = protocolDAO.getProtocolCarModelOptionTransactionList(
					null,
					protocolCarModelEO.getProtocolCarModelId(),
					null);
			for (BCcProtocolCarModelOptionTransactionEO protocolCarModelOptionTransactionEO : protocolCarModelOptionTransactionList) {
				protocolDAO.deleteProtocolCarModelOptionTransaction(protocolCarModelOptionTransactionEO);
			}
			List<BCcProtocolCarModelVersionTransactionEO> protocolCarModelVersionTransactionList = protocolDAO.getProtocolCarModelVersionTransactionList(
					null,
					protocolCarModelEO.getProtocolCarModelId(),
					null);
			for (BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO : protocolCarModelVersionTransactionList) {
				protocolDAO.deleteProtocolCarModelVersionTransaction(protocolCarModelVersionTransactionEO);
			}

			protocolCoreService.deleteProtocolCarModel(aModificationContext, protocolCarModelEO.getProtocolCarModelId());
		}

		if (!customProtocolBaseConditionCarModelSet.isEmpty()) {
			protocolDAO.flush();

			for (BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO : customProtocolBaseConditionCarModelSet) {

				List<BCcProtocolCarModelEO> referencedProtocolCarModelList = protocolDAO.getProtocolCarModelList(
						aProtocolId,
						protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(), null);
				if (referencedProtocolCarModelList.isEmpty()) {
					BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();

					/* Delete pending transactions */
					List<BCcCarModelTransactionEO> carModelTransactionList = carModelDAO.getCarModelTransactionList(carModelEO.getCarModelId());
					for (BCcCarModelTransactionEO carModelTransactionEO : carModelTransactionList) {
						carModelDAO.deleteCarModelTransaction(carModelTransactionEO);
					}

					protocolDAO.deleteProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
					carModelDAO.deleteCarModel(carModelEO);
				}
			}
		}
	}

	private void validateProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModelEO) {

		if (aProtocolCarModelEO.getCarCount() != null && aProtocolCarModelEO.getCarCount() > 0) {
			if (aProtocolCarModelEO.getDiscount() == null || BigDecimal.ZERO.compareTo(aProtocolCarModelEO.getDiscount()) > 0) {
				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOL_FACADE_EMPTYDISCOUNT,
						aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel().getCarModelName());

				throw localizableException(message, null, BCnMessageType.WARNING);
			}
		}
	}

	private void validateProtocolCarModelTransaction(
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcDataId aTransactionId) {

		if (!BCsObjectUtils.objectsEqual(aProtocolCarModelTransactionEO.getTransaction().getTransactionId(), aTransactionId)) {
			throw new IllegalArgumentException(
					"The protocol car model transaction [" + aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId()
							+ "] doesn't belong to the transaction [" + aTransactionId + "]!");
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void rollbackProtocolCarModelTransaction(BCcDataId aProtocolId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateTransaction(sessionUser, transactionEO, BCnTransactionContext.PROTOCOL_CAR_MODEL_LIST, null, aProtocolId);

		systemDAO.deleteTransaction(transactionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCarModelDetailOTO getCarModelDetail(BCcDataId aProtocolCarModelId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel;
		if (aTransactionId == null) {
			permissionLevel = protocolSecurityResolver.resolveProtocolCarModelViewingPermissionLevel(sessionUser, aProtocolCarModelId);
		}
		else {
			permissionLevel = protocolSecurityResolver.resolveProtocolCarModelModificationPermissionLevel(sessionUser, aProtocolCarModelId);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user can not access car model detail!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCnPermissionLevel marketFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel mandantFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carLineFieldPermissionLevel =
				aTransactionId != null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
		BCnPermissionLevel carUtilizationFieldPermissionLevel =
				aTransactionId != null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
		BCnPermissionLevel yearFieldPermissionLevel =
				aTransactionId != null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
		BCnPermissionLevel carModelNameFieldPermissionLevel =
				aTransactionId != null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
		BCnPermissionLevel activeFieldPermissionLevel = BCnPermissionLevel.DISABLED;
		BCnPermissionLevel carModelAttributeModificationPermissionLevel =
				aTransactionId != null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
		BCnPermissionLevel carModelCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelModificationPermissionLevel =
				aTransactionId != null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelVersionListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel defaultCarModelVersionModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel affectedCarModelVersionCodesReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);

		if (protocolCarModelContext.getProtocolCarModelTransaction() != null) {
			validateProtocolCarModelTransaction(protocolCarModelContext.getProtocolCarModelTransaction(), aTransactionId);
		}

		if (aTransactionId != null) {
			validateProtocolCarModelListTransaction(sessionUser, aTransactionId, protocolCarModelContext.getProtocolId());
		}

		BCiCarModelIdent carModelIdent = protocolCarModelContext.getCarModelIdent();
		BCiCarModelEO carModelEO = carModelDAO.getCarModel(carModelIdent);

		BCnPermissionLevel carModelHistoryListViewingPermissionLevel = carModelIdent.getCarModelId() != null
				? adminSecurityResolver.resolveCarModelHistoryListViewingPermissionLevel(sessionUser, carModelIdent.getCarModelId())
				: BCnPermissionLevel.HIDDEN;

		return carModelTOResolver.getCarModelDetail(
				sessionUser,
				carModelEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				carLineFieldPermissionLevel,
				carUtilizationFieldPermissionLevel,
				yearFieldPermissionLevel,
				carModelNameFieldPermissionLevel,
				activeFieldPermissionLevel,
				carModelAttributeModificationPermissionLevel,
				carModelCopyingPermissionLevel,
				carModelModificationPermissionLevel,
				carModelDeletionPermissionLevel,
				carModelVersionListViewingPermissionLevel,
				defaultCarModelVersionModificationPermissionLevel,
				affectedCarModelVersionCodesReportGenerationPermissionLevel,
				carModelHistoryListViewingPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_CAR_MODEL, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiCarModelDetailOTO getCarModelDetailForNew(BCcDataId aProtocolId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();

		validateProtocolCarModelListTransaction(sessionUser, aTransactionId, aProtocolId);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolTransactionEO protocolTransactionEO = protocolDAO.getProtocolTransaction(aProtocolId, aTransactionId);
		validateTransactionOptimisticLocking(protocolTransactionEO.getProtocol(), protocolTransactionEO.getOriginalChangeTimestamp());

		BCcProtocolTypeEO protocolTypeEO = protocolTransactionEO.getProtocolBaseCondition().getProtocolType();
		BCcMarketMandantEO marketMandantEO = protocolTypeEO.getMarketMandant();

		return carModelTOResolver.getCarModelDetailForNew(
				sessionUser,
				marketMandantEO.getMarket(),
				marketMandantEO.getMandant(),
				protocolTransactionEO.getProtocol().getOriginType(),
				BCnCarModelType.CUSTOM,
				null,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_CAR_MODEL, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolCarModelModificationResultOTO createCarModel(
			BCcDataId aProtocolId,
			BCcDataId aTransactionId,
			BCiCarModelITO aCarModelITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolTransactionEO protocolTransactionEO = validateAndLockProtocolCarModelListTransaction(
				sessionUser,
				aProtocolId,
				aTransactionId);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolTransactionEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
		BCcMarketMandantEO marketMandantEO = protocolTypeEO.getMarketMandant();

		BCcDataId carModelTransactionId = carModelTOResolver.createCarModelTransaction(
				sessionUser,
				aTransactionId,
				protocolTransactionEO.getProtocol().getOriginType(),
				marketMandantEO,
				BCnCarModelType.CUSTOM,
				aCarModelITO);

		BCcCarModelTransactionEO carModelTransactionEO = carModelDAO.getCarModelTransaction(carModelTransactionId, LockMode.NONE);

		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = new BCcProtocolCarModelTransactionEO();
		fillProtocolCarModelTransactionEO(protocolCarModelTransactionEO, protocolTransactionEO, null, carModelTransactionEO);
		protocolCarModelTransactionEO.setDiscountType(protocolBaseConditionEO.getDefaultDiscountType());

		protocolCarModelTransactionEO = protocolDAO.insertProtocolCarModelTransaction(protocolCarModelTransactionEO);
		protocolTransactionEO.setCurrentProfitabilityStudyValid(false);

		protocolCoreService.validateProtocolCarModels(aProtocolId, aTransactionId);

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = resolveProtocolCarModelModificationResult(
				sessionUser,
				null,
				protocolCarModelTransactionEO.getProtocolCarModelTransactionId(),
				protocolTransactionEO,
				protocolTransactionEO.getTransaction(),
				null);

		return protocolCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolCarModelModificationResultOTO modifyCarModel(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			Long aChangeTimestamp,
			BCiCarModelITO aCarModelITO,
			Long aCarModelChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = modifyProtocolCarModelCarModelValue(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				null,
				(aProtocolCarModelContext, aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> updateCarModel(
						sessionUser,
						aProtocolCarModelContext,
						aProtocolTransactionEO,
						aProtocolCarModelTransactionEO,
						aCarModelITO,
						aCarModelChangeTimestamp),
				null,
				true);

		return protocolCarModelModificationResultOTO;
	}

	private void updateCarModel(
			BCiSessionUser aSessionUser,
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcProtocolTransactionEO aProtocolTransactionEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCiCarModelITO aCarModelITO, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelTransactionEO carModelTransactionEO = aProtocolCarModelTransactionEO.getCarModelTransaction();
		if (carModelTransactionEO == null) {
			BCcProtocolEO protocolEO = aProtocolCarModelTransactionEO.getEffectiveProtocol();

			BCcDataId carModelTransactionId = carModelTOResolver.createCarModelTransaction(
					aSessionUser,
					aProtocolTransactionEO.getTransaction().getTransactionId(),
					protocolEO.getOriginType(),
					protocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant(),
					BCnCarModelType.CUSTOM,
					aCarModelITO);
			carModelTransactionEO = carModelDAO.getCarModelTransaction(carModelTransactionId, LockMode.NONE);

			if (aProtocolCarModelTransactionEO.getProtocolCarModel() != null) {
				BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolCarModelTransactionEO.getProtocolCarModel().getProtocolBaseConditionCarModel();
				BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();

				carModelTransactionEO.setCarModel(carModelEO);
				carModelTransactionEO.setOriginalChangeDate(carModelEO.getChangeDate());
			}

			aProtocolCarModelTransactionEO.setCarModelTransaction(carModelTransactionEO);
		}
		else {
			carModelTOResolver.modifyCarModelTransaction(
					aSessionUser,
					carModelTransactionEO.getCarModelTransactionId(),
					aCarModelITO,
					aChangeTimestamp,
					carModelTransactionEO.getCarModelType());
		}

		recalculateProtocolCarModelOptions(aProtocolCarModelContext, aProtocolCarModelTransactionEO, carModelTransactionEO);
		recalculateProtocolCarModelVersions(aProtocolCarModelContext, aProtocolCarModelTransactionEO, carModelTransactionEO);

		protocolCoreService.validateProtocolCarModels(
				aProtocolTransactionEO.getProtocol().getProtocolId(),
				aProtocolTransactionEO.getTransactionId());
	}

	private void recalculateProtocolCarModelVersions(
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcCarModelTransactionEO aCarModelTransactionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcTransactionEO transactionEO = aProtocolCarModelTransactionEO.getTransaction();
		BCcProtocolCarModelEO protocolCarModelEO = aProtocolCarModelTransactionEO.getProtocolCarModel();

		Map<BCcDataId, BCcCarModelVersionEO> carModelVersionMap = aCarModelTransactionEO.getCarModelVersionCollection()
				.stream()
				.filter(e -> !e.isDeleted())
				.collect(Collectors.toMap(e -> e.getExternalCarModelVersion().getExternalCarModelVersionId(), e -> e));
		Collection<BCcProtocolCarModelVersionTransactionEO> protocolCarModelVersionTransactionCollection = protocolDAO.getProtocolCarModelVersionTransactionList(
				transactionEO.getTransactionId(),
				null,
				aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId());

		List<BCcProtocolCarModelVersionEffectiveData> updatedProtocolCarModelVersionEffectiveDataList = new ArrayList<>();
		Set<BCcDataId> protocolCarModelVersionIdSet = new HashSet<>();
		for (BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO : protocolCarModelVersionTransactionCollection) {

			BCcCarModelVersionEO carModelVersionEO = resolveCarModelVersion(protocolCarModelVersionTransactionEO);
			BCcProtocolCarModelVersionEO protocolCarModelVersionEO = protocolCarModelVersionTransactionEO.getProtocolCarModelVersion();
			BCcCarModelVersionEO recalculatedCarModelVersionEO = carModelVersionMap.get(carModelVersionEO.getExternalCarModelVersion().getExternalCarModelVersionId());

			if (BCsObjectUtils.objectsEqual(carModelVersionEO, recalculatedCarModelVersionEO)) {
				updatedProtocolCarModelVersionEffectiveDataList.add(new BCcProtocolCarModelVersionEffectiveData(protocolCarModelVersionTransactionEO));
				continue;
			}

			if (protocolCarModelVersionEO == null) {
				if (recalculatedCarModelVersionEO != null) {
					protocolCarModelVersionTransactionEO.setCarModelVersion(recalculatedCarModelVersionEO);
					updatedProtocolCarModelVersionEffectiveDataList.add(new BCcProtocolCarModelVersionEffectiveData(
							protocolCarModelVersionTransactionEO));
				}
				else {
					protocolDAO.deleteProtocolCarModelVersionTransaction(protocolCarModelVersionTransactionEO);
				}
			}
			else {
				protocolCarModelVersionIdSet.add(protocolCarModelVersionEO.getProtocolCarModelVersionId());

				protocolCarModelVersionTransactionEO.setSelected(null);
				protocolCarModelVersionTransactionEO.setCarCount(null);
				protocolCarModelVersionTransactionEO.setDeleted(true);

				updatedProtocolCarModelVersionEffectiveDataList.add(new BCcProtocolCarModelVersionEffectiveData(
						protocolCarModelVersionTransactionEO));

				if (recalculatedCarModelVersionEO != null && !Boolean.TRUE.equals(protocolCarModelVersionTransactionEO.isDeleted())) {
					BCcProtocolCarModelVersionTransactionEO newProtocolCarModelVersionTransactionEO = resolveNewProtocolCarModelVersionTransaction(
							aProtocolCarModelContext,
							null,
							recalculatedCarModelVersionEO.getCarModelVersionId(),
							transactionEO,
							protocolCarModelVersionTransactionEO.getSelected(),
							protocolCarModelVersionTransactionEO.getCarCount(),
							protocolCarModelVersionTransactionEO.isDeleted());

					updatedProtocolCarModelVersionEffectiveDataList.add(new BCcProtocolCarModelVersionEffectiveData(
							newProtocolCarModelVersionTransactionEO));
				}
			}
		}

		if (protocolCarModelEO != null) {
			protocolCarModelEO.getProtocolCarModelVersionCollection().stream().filter(e -> !protocolCarModelVersionIdSet.contains(e.getProtocolCarModelVersionId())).forEach(
					protocolCarModelVersionEO -> {
						BCcCarModelVersionEO carModelVersionEO = protocolCarModelVersionEO.getCarModelVersion();
						BCcCarModelVersionEO recalculatedCarModelVersionEO = carModelVersionMap.get(carModelVersionEO.getExternalCarModelVersion().getExternalCarModelVersionId());

						if (BCsObjectUtils.objectsEqual(carModelVersionEO, recalculatedCarModelVersionEO)) {
							updatedProtocolCarModelVersionEffectiveDataList.add(new BCcProtocolCarModelVersionEffectiveData(protocolCarModelVersionEO));
						}
						else {
							BCcProtocolCarModelVersionTransactionEO deletedProtocolCarModelVersionTransactionEO = resolveNewProtocolCarModelVersionTransaction(
									aProtocolCarModelContext,
									protocolCarModelVersionEO,
									carModelVersionEO.getCarModelVersionId(),
									transactionEO,
									null,
									null,
									true);
							updatedProtocolCarModelVersionEffectiveDataList.add(new BCcProtocolCarModelVersionEffectiveData(
									deletedProtocolCarModelVersionTransactionEO));
							if (recalculatedCarModelVersionEO != null) {
								BCcProtocolCarModelVersionTransactionEO newProtocolCarModelVersionTransactionEO = resolveNewProtocolCarModelVersionTransaction(
										aProtocolCarModelContext,
										null,
										recalculatedCarModelVersionEO.getCarModelVersionId(),
										transactionEO,
										protocolCarModelVersionEO.getSelected(),
										protocolCarModelVersionEO.getCarCount(),
										false);

								updatedProtocolCarModelVersionEffectiveDataList.add(new BCcProtocolCarModelVersionEffectiveData(
										newProtocolCarModelVersionTransactionEO));
							}
						}

					});
		}

		carModelVersionAssignmentTOResolver.updateCarModelVersionsCarCount(
				aProtocolCarModelTransactionEO.getCarCount(),
				false, updatedProtocolCarModelVersionEffectiveDataList,
				null,
				(aProtocolCarModelVersionEffectiveData, aCarModelVersionCount) -> updateProtocolCarModelVersionCarCount(
						aProtocolCarModelContext,
						transactionEO.getTransactionId(),
						aProtocolCarModelVersionEffectiveData,
						aCarModelVersionCount));

	}

	private void recalculateProtocolCarModelOptions(
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcCarModelTransactionEO aCarModelTransactionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcTransactionEO transactionEO = aProtocolCarModelTransactionEO.getTransaction();
		BCcProtocolCarModelEO protocolCarModelEO = aProtocolCarModelTransactionEO.getProtocolCarModel();

		BCcDateRange carModelOptionValidityRange = resolveCarModelOptionValidityRange(aProtocolCarModelContext);

		Map<BCcDataId, BCcCarModelOptionEO> carModelOptionMap = aCarModelTransactionEO.getCarModelOptionCollection()
				.stream()
				.filter(e -> !e.isDeleted())
				.filter(e -> BCsCommonUtils.resolveIntersection(
						carModelOptionValidityRange,
						BCcDateRange.of(e.getValidSince(), e.getValidUntil())) != null)
				.collect(Collectors.toMap(e -> e.getExternalCarModelOption().getExternalCarModelOptionId(), e -> e));

		Collection<BCcProtocolCarModelOptionTransactionEO> protocolCarModelOptionTransactionCollection = protocolDAO.getProtocolCarModelOptionTransactionList(
				transactionEO.getTransactionId(),
				null,
				aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId());
		Set<BCcDataId> protocolCarModelOptionIdSet = new HashSet<>();
		for (BCcProtocolCarModelOptionTransactionEO protocolCarModelOptionTransactionEO : protocolCarModelOptionTransactionCollection) {

			BCcCarModelOptionEO carModelOptionEO = resolveCarModelOption(protocolCarModelOptionTransactionEO);
			BCcProtocolCarModelOptionEO protocolCarModelOptionEO = protocolCarModelOptionTransactionEO.getProtocolCarModelOption();
			BCcCarModelOptionEO recalculatedCarModelOptionEO = carModelOptionMap.get(carModelOptionEO.getExternalCarModelOption().getExternalCarModelOptionId());

			if (BCsObjectUtils.objectsEqual(carModelOptionEO, recalculatedCarModelOptionEO)) {
				continue;
			}

			if (protocolCarModelOptionEO == null) {
				if (recalculatedCarModelOptionEO != null) {
					protocolCarModelOptionTransactionEO.setCarModelOption(recalculatedCarModelOptionEO);
				}
				else {
					protocolDAO.deleteProtocolCarModelOptionTransaction(protocolCarModelOptionTransactionEO);
				}
			}
			else {
				protocolCarModelOptionIdSet.add(protocolCarModelOptionEO.getProtocolCarModelOptionId());

				protocolCarModelOptionTransactionEO.setDiscount(null);
				protocolCarModelOptionTransactionEO.setDiscountAmount(null);
				protocolCarModelOptionTransactionEO.setDeleted(true);

				if (recalculatedCarModelOptionEO != null && !Boolean.TRUE.equals(protocolCarModelOptionTransactionEO.isDeleted())) {
					resolveNewProtocolCarModelOptionTransaction(
							aProtocolCarModelContext,
							null,
							recalculatedCarModelOptionEO.getCarModelOptionId(),
							transactionEO,
							protocolCarModelOptionTransactionEO.getSelected(),
							protocolCarModelOptionTransactionEO.getDiscount(),
							protocolCarModelOptionTransactionEO.getDiscountAmount(),
							protocolCarModelOptionTransactionEO.isDeleted());
				}
			}
		}

		if (protocolCarModelEO != null) {
			protocolCarModelEO.getProtocolCarModelOptionCollection().stream().filter(e -> !protocolCarModelOptionIdSet.contains(e.getProtocolCarModelOptionId())).forEach(
					protocolCarModelOptionEO -> {
						BCcCarModelOptionEO carModelOptionEO = protocolCarModelOptionEO.getCarModelOption();
						BCcCarModelOptionEO recalculatedCarModelOptionEO = carModelOptionMap.get(carModelOptionEO.getExternalCarModelOption().getExternalCarModelOptionId());

						if (!BCsObjectUtils.objectsEqual(carModelOptionEO, recalculatedCarModelOptionEO)) {
							resolveNewProtocolCarModelOptionTransaction(
									aProtocolCarModelContext,
									protocolCarModelOptionEO,
									carModelOptionEO.getCarModelOptionId(),
									transactionEO,
									null,
									null,
									null,
									true);
							if (recalculatedCarModelOptionEO != null) {
								resolveNewProtocolCarModelOptionTransaction(
										aProtocolCarModelContext,
										null,
										recalculatedCarModelOptionEO.getCarModelOptionId(),
										transactionEO,
										protocolCarModelOptionEO.getSelected(),
										protocolCarModelOptionEO.getDiscount(),
										protocolCarModelOptionEO.getDiscountAmount(), false);
							}
						}
					});
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_CAR_MODEL, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolCarModelModificationResultOTO addCarModel(
			BCcDataId aProtocolId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolTransactionEO protocolTransactionEO = validateAndLockProtocolCarModelListTransaction(
				sessionUser,
				aProtocolId,
				aTransactionId);

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				aProtocolBaseConditionCarModelId,
				LockMode.NONE);

		Set<BCcDataId> excludedProtocolBaseConditionCarModelIdSet = resolveExcludedProtocolBaseConditionCarModelIdSet(protocolTransactionEO);

		BCcDataId protocolCarModelTransactionId = addCarModel(
				protocolBaseConditionCarModelEO,
				protocolTransactionEO,
				excludedProtocolBaseConditionCarModelIdSet);

		protocolDAO.flush();
		protocolCoreService.validateProtocolCarModels(aProtocolId, aTransactionId);

		protocolTransactionEO.setCurrentProfitabilityStudyValid(false);

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = resolveProtocolCarModelModificationResult(
				sessionUser,
				null,
				protocolCarModelTransactionId,
				protocolTransactionEO,
				protocolTransactionEO.getTransaction(),
				null);

		return protocolCarModelModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_CAR_MODEL, paramName = PROTOCOL_ID_PARAM_NAME)
	public List<BCiProtocolBaseConditionCarModelOTO> getAvailableCarModelList(
			BCcDataId aProtocolId,
			BCcDataId aTransactionId,
			Boolean aOnlyOpenCarModels,
			Boolean aOnlySignificantCarModels,
			String aSearchPattern) {

		return resolveAvailableCarModelList(
				aProtocolId,
				aTransactionId,
				aOnlyOpenCarModels,
				aOnlySignificantCarModels,
				false,
				true,
				aSearchPattern);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_CAR_MODEL_LIST, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiModificationResultOTO addCarModelList(
			BCcDataId aProtocolId,
			BCcDataId aTransactionId,
			List<BCcDataId> aProtocolBaseConditionCarModelIdList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolTransactionEO protocolTransactionEO = validateAndLockProtocolCarModelListTransaction(
				sessionUser,
				aProtocolId,
				aTransactionId);
		Set<BCcDataId> excludedProtocolBaseConditionCarModelIdSet = resolveExcludedProtocolBaseConditionCarModelIdSet(protocolTransactionEO);

		for (BCcDataId protocolBaseConditionCarModelId : aProtocolBaseConditionCarModelIdList) {
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelId,
					LockMode.NONE);
			addCarModel(protocolBaseConditionCarModelEO, protocolTransactionEO, excludedProtocolBaseConditionCarModelIdSet);
		}

		protocolDAO.flush();
		protocolCoreService.validateProtocolCarModels(aProtocolId, aTransactionId);

		protocolTransactionEO.setCurrentProfitabilityStudyValid(false);

		BCiModificationResultOTO modificationResultOTO = protocolDiscountTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				true,
				null);

		return modificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_CAR_MODEL_LIST, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiAvailableProtocolBaseConditionCarModelDetailOTO getAvailableCarModelDetail(BCcDataId aProtocolId, BCcDataId aTransactionId) {

		List<BCiProtocolBaseConditionCarModelOTO> protocolBaseConditionCarModelList = resolveAvailableCarModelList(
				aProtocolId,
				aTransactionId,
				false,
				false,
				true,
				false,
				null);

		BCiAvailableProtocolBaseConditionCarModelDetailOTO availableProtocolBaseConditionCarModelDetailOTO = protocolBaseConditionTOHelper.fillAvailableProtocolBaseConditionCarModelDetailOTO(
				new BCcgdAvailableProtocolBaseConditionCarModelDetailOTO(),
				protocolBaseConditionCarModelList);

		return availableProtocolBaseConditionCarModelDetailOTO;
	}

	private Set<BCcDataId> resolveExcludedProtocolBaseConditionCarModelIdSet(BCcProtocolTransactionEO aProtocolTransactionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataId protocolId = aProtocolTransactionEO.getProtocolId();
		BCcDataId transactionId = aProtocolTransactionEO.getTransactionId();

		List<BCcProtocolCarModelTransactionEO> protocolCarModelTransactionList = protocolDAO.getProtocolCarModelTransactionList(
				protocolId,
				transactionId,
				null,
				aProtocolTransactionEO.getValidUntil(),
				aProtocolTransactionEO.getValidSince(),
				null);

		Map<BCcDataId, Boolean> protocolBaseConditionCarModelIdMap = protocolCarModelTransactionList.stream()
				.filter(e -> e.getProtocolBaseConditionCarModel() != null || e.getProtocolCarModel() != null)
				.collect(Collectors.toMap(
						a -> {
							if (a.getProtocolBaseConditionCarModel() != null) {
								return a.getProtocolBaseConditionCarModel().getProtocolBaseConditionCarModelId();
							}
							else {
								return a.getProtocolCarModel().getProtocolBaseConditionCarModel().getProtocolBaseConditionCarModelId();
							}
						},
						BCcProtocolCarModelTransactionEO::isDeleted
				));

		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
				protocolId,
				null,
				aProtocolTransactionEO.getValidUntil(),
				aProtocolTransactionEO.getValidSince(),
				null,
				null,
				null,
				null,
				null,
				false);

		Set<BCcDataId> excludedProtocolBaseConditionCarModelIdSet = protocolCarModelList.stream()
				.map(BCcProtocolCarModelEO::getProtocolBaseConditionCarModel)
				.map(BCcProtocolBaseConditionCarModelEO::getProtocolBaseConditionCarModelId)
				.filter(id -> !protocolBaseConditionCarModelIdMap.containsKey(id) || !protocolBaseConditionCarModelIdMap.get(id))
				.collect(Collectors.toSet());

		Set<BCcDataId> protocolBaseConditionCarModelIdSet = protocolBaseConditionCarModelIdMap.entrySet().stream()
				.filter(e -> !e.getValue())
				.map(Map.Entry::getKey)
				.collect(Collectors.toSet());

		excludedProtocolBaseConditionCarModelIdSet.addAll(protocolBaseConditionCarModelIdSet);

		return excludedProtocolBaseConditionCarModelIdSet;
	}

	private BCcDataId addCarModel(
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcProtocolTransactionEO aProtocolTransactionEO,
			Set<BCcDataId> aExcludedProtocolBaseConditionCarModelIdSet) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolTransactionEO.getProtocolBaseCondition();
		BCcDataId protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId();

		if (!BCsObjectUtils.objectsEqual(
				aProtocolBaseConditionCarModelEO.getProtocolBaseCondition(),
				protocolBaseConditionEO)) {
			throw new IllegalArgumentException("This protocol base condition car model [" + protocolBaseConditionCarModelId
					+ " cannot be added. The car model doesn't belong to the underlaying protocol base condition!");
		}

		if (aExcludedProtocolBaseConditionCarModelIdSet.contains(protocolBaseConditionCarModelId)) {
			throw new IllegalArgumentException(
					"This protocol base condition car model [" + protocolBaseConditionCarModelId + "] cannot be added. It has been already added!");
		}

		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
		BigDecimal discount;
		BigDecimal dealerRestMargin;
		BigDecimal dealerRestMarginAmount;
		if (!protocolTypeEO.isCarCountRequired()) {
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelId,
					LockMode.NONE);

			discount = protocolBaseConditionCarModelEO.getDefaultDiscount();
			dealerRestMargin = protocolBaseConditionCarModelEO.getDefaultDealerRestMargin();
			dealerRestMarginAmount = protocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount();
		}
		else {
			discount = null;
			dealerRestMargin = null;
			dealerRestMarginAmount = null;
		}

		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = protocolDAO.findProtocolCarModelTransaction(
				aProtocolTransactionEO.getProtocol().getProtocolId(),
				protocolBaseConditionCarModelId,
				aProtocolTransactionEO.getTransaction().getTransactionId());
		if (protocolCarModelTransactionEO != null) {
			if (!protocolCarModelTransactionEO.isDeleted()) {
				throw new IllegalStateException(
						"The protocol car model transaction [" + protocolCarModelTransactionEO.getProtocolCarModelTransactionId()
								+ "] was found but the record was supposed as deleted!");
			}
			if (protocolCarModelTransactionEO.getProtocolCarModel() != null) {
				validateTransactionOptimisticLocking(
						protocolCarModelTransactionEO.getProtocolCarModel(),
						protocolCarModelTransactionEO.getOriginalChangeTimestamp());
			}
			else if (protocolCarModelTransactionEO.getOriginalChangeTimestamp() != null) {
				throw new IllegalStateException(
						"The protocol car model transaction [" + protocolCarModelTransactionEO.getProtocolCarModelTransactionId()
								+ "] was found but the record was supposed as deleted!");
			}
			protocolCarModelTransactionEO.setDeleted(false);
			protocolCarModelTransactionEO.setCarCount(null);
			protocolCarModelTransactionEO.setCarModelComment(null);
			protocolCarModelTransactionEO.setPremiumComment(null);
		}
		else {
			protocolCarModelTransactionEO = new BCcProtocolCarModelTransactionEO();
			fillProtocolCarModelTransactionEO(protocolCarModelTransactionEO, aProtocolTransactionEO, aProtocolBaseConditionCarModelEO, null);
		}

		protocolCarModelTransactionEO.setDiscount(discount);
		protocolCarModelTransactionEO.setDiscountType(protocolBaseConditionEO.getDefaultDiscountType());

		protocolCarModelTransactionEO.setDealerRestMargin(dealerRestMargin);
		protocolCarModelTransactionEO.setDealerRestMarginAmount(dealerRestMarginAmount);

		if (protocolCarModelTransactionEO.getProtocolCarModelTransactionId() == null) {
			BCcProtocolCarModelTransactionEO newProtocolCarModelTransactionEO = protocolDAO.insertProtocolCarModelTransaction(
					protocolCarModelTransactionEO);

			if (protocolCarModelTransactionEO.getProtocolCarModel() == null) {
				BCcCarModelEO carModelEO = protocolCarModelTransactionEO.getProtocolBaseConditionCarModel().getCarModel();

				Map<BCcExternalCarModelOptionEO, BigDecimal> defaultOptionDiscountMap = protocolBaseConditionEO.getProtocolBaseConditionOptionCollection().stream()
						.filter(e -> e.getDiscount() != null)
						.collect(Collectors.toMap(
								BCcProtocolBaseConditionOptionEO::getExternalCarModelOption,
								BCcProtocolBaseConditionOptionEO::getDiscount));

				carModelEO.getCarModelOptionCollection().stream()
						.filter(e -> defaultOptionDiscountMap.containsKey(e.getExternalCarModelOption()))
						.forEach(aCarModelOptionEO -> {
							BigDecimal discountOption = defaultOptionDiscountMap.get(aCarModelOptionEO.getExternalCarModelOption());

							BCcProtocolCarModelOptionTransactionEO protocolCarModelOptionTransactionEO = new BCcProtocolCarModelOptionTransactionEO();
							protocolCarModelOptionTransactionEO.setProtocolCarModelTransaction(newProtocolCarModelTransactionEO);
							protocolCarModelOptionTransactionEO.setCarModelOption(aCarModelOptionEO);
							protocolCarModelOptionTransactionEO.setTransaction(aProtocolTransactionEO.getTransaction());
							protocolCarModelOptionTransactionEO.setSelected(true);
							protocolCarModelOptionTransactionEO.setDiscount(discountOption);

							protocolDAO.insertProtocolCarModelOptionTransaction(protocolCarModelOptionTransactionEO);
						});
			}
		}

		BCcDataId protocolCarModelId = protocolCoreService.encodeProtocolCarModelDataId(
				protocolCarModelTransactionEO.getProtocolCarModel() != null
						? protocolCarModelTransactionEO.getProtocolCarModel().getProtocolCarModelId()
						: null,
				protocolCarModelTransactionEO.getProtocolCarModelTransactionId());
		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(
				protocolCarModelId,
				protocolCarModelTransactionEO.getTransaction().getTransactionId());

		updateCarModelVersionsCount(
				protocolCarModelContext,
				protocolCarModelTransactionEO,
				protocolBaseConditionCarModelId,
				BCsCommonUtils.coalesce(protocolCarModelTransactionEO.getCarCount(), 0),
				true);

		return protocolCarModelTransactionEO.getProtocolCarModelTransactionId();
	}

	private List<BCiProtocolBaseConditionCarModelOTO> resolveAvailableCarModelList(
			BCcDataId aProtocolId,
			BCcDataId aTransactionId,
			Boolean aOnlyOpenCarModels,
			Boolean aOnlySignificantCarModels,
			Boolean aOnlySelectableCarModels,
			boolean aLimitMaxCount,
			String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		validateProtocolCarModelListTransaction(sessionUser, aTransactionId, aProtocolId);

		boolean onlyOpenCarModels = Boolean.TRUE.equals(aOnlyOpenCarModels);
		boolean onlySignificantCarModels = Boolean.TRUE.equals(aOnlySignificantCarModels);
		boolean onlySelectableCarModels = Boolean.TRUE.equals(aOnlySelectableCarModels);

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCcProtocolTransactionEO protocolTransactionEO = protocolDAO.getProtocolTransaction(aProtocolId, aTransactionId);
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolTransactionEO.getProtocolBaseCondition();

		Set<BCcDataId> excludedProtocolBaseConditionCarModelIdSet = resolveExcludedProtocolBaseConditionCarModelIdSet(protocolTransactionEO);

		List<BCiProtocolBaseConditionCarModelOTO> protocolBaseConditionCarModelList = protocolTOResolver.resolveAvailableCarModelList(
				protocolEO,
				protocolBaseConditionEO,
				onlyOpenCarModels,
				onlySignificantCarModels,
				onlySelectableCarModels,
				aLimitMaxCount,
				aSearchPattern,
				excludedProtocolBaseConditionCarModelIdSet);

		return protocolBaseConditionCarModelList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.REMOVE_PROTOCOL_CAR_MODEL, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolCarModelModificationResultOTO removeCarModel(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCnProtocolCarModelRemovalType aRemovalType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);
		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = protocolCarModelContext.getProtocolCarModelTransaction();
		BCcProtocolCarModelEO protocolCarModelEO = protocolCarModelContext.getProtocolCarModel();

		validateProtocolCarModelListTransaction(sessionUser, transactionEO.getTransactionId(), protocolCarModelContext.getProtocolId());

		if (protocolCarModelTransactionEO != null) {
			validateProtocolCarModelTransaction(protocolCarModelTransactionEO, aTransactionId);

			if (!protocolCarModelTransactionEO.isDeleted()) {

				if (protocolCarModelTransactionEO.getProtocolCarModel() == null) {
					if (!BCnProtocolCarModelRemovalType.DELETION.equals(aRemovalType)) {
						throw new IllegalArgumentException("The new created car model can only be deleted!");
					}

					protocolDAO.deleteProtocolCarModelTransaction(protocolCarModelTransactionEO);
				}
				else {
					if (BCnProtocolCarModelRemovalType.DELETION.equals(aRemovalType)) {
						protocolCarModelTransactionEO.setDeleted(true);
					}
					else if (BCnProtocolCarModelRemovalType.SHORTEN_CAR_MODEL_PERIOD.equals(aRemovalType)) {
						throw new UnsupportedOperationException("The removal type [" + aRemovalType + "] hasn't been supported yet!");
					}
					else {
						throw new IllegalStateException("Unknown removal type [" + aRemovalType + "]!");
					}
				}
			}
		}
		else {
			if (!BCnProtocolCarModelRemovalType.DELETION.equals(aRemovalType)) {
				throw new UnsupportedOperationException("The removal type [" + aRemovalType + "] hasn't been supported yet!");
			}

			protocolCarModelTransactionEO = new BCcProtocolCarModelTransactionEO();
			fillProtocolCarModelTransactionEO(
					protocolCarModelTransactionEO,
					protocolCarModelEO,
					transactionEO,
					protocolCarModelEO.getValidSince(),
					protocolCarModelEO.getValidUntil(),
					protocolCarModelEO.getChangeTimestamp());
			protocolCarModelTransactionEO.setDeleted(true);

			protocolDAO.insertProtocolCarModelTransaction(protocolCarModelTransactionEO);
		}

		BCcProtocolTransactionEO protocolTransactionEO = protocolDAO.getProtocolTransaction(
				protocolCarModelContext.getProtocolId(),
				transactionEO.getTransactionId());
		protocolTransactionEO.setCurrentProfitabilityStudyValid(false);

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = resolveProtocolCarModelModificationResult(
				sessionUser,
				null,
				null,
				protocolTransactionEO,
				transactionEO,
				null);

		return protocolCarModelModificationResultOTO;
	}

	private BCcProtocolTransactionEO validateAndLockProtocolCarModelListTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aTransactionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateProtocolCarModelListTransaction(aSessionUser, transactionEO.getTransactionId(), aProtocolId);

		BCcProtocolTransactionEO protocolTransactionEO = protocolDAO.getProtocolTransaction(aProtocolId, aTransactionId);
		validateTransactionOptimisticLocking(protocolTransactionEO.getProtocol(), protocolTransactionEO.getOriginalChangeTimestamp());

		return protocolTransactionEO;
	}

	private void fillProtocolCarModelTransactionEO(
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcProtocolTransactionEO aProtocolTransactionEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcCarModelTransactionEO aCarModelTransactionEO) {

		String protocolCarModelCode = generateProtocolCarModelCode(aProtocolTransactionEO);

		aProtocolCarModelTransactionEO.setProtocol(aProtocolTransactionEO.getProtocol());
		aProtocolCarModelTransactionEO.setProtocolBaseConditionCarModel(aProtocolBaseConditionCarModelEO);
		aProtocolCarModelTransactionEO.setProtocolCarModel(null);
		aProtocolCarModelTransactionEO.setCarModelTransaction(aCarModelTransactionEO);
		aProtocolCarModelTransactionEO.setTransaction(aProtocolTransactionEO.getTransaction());
		aProtocolCarModelTransactionEO.setProtocolCarModelCode(protocolCarModelCode);
		aProtocolCarModelTransactionEO.setValidSince(aProtocolTransactionEO.getValidSince());
		aProtocolCarModelTransactionEO.setValidUntil(aProtocolTransactionEO.getValidUntil());
		aProtocolCarModelTransactionEO.setCarCount(null);
		aProtocolCarModelTransactionEO.setDiscount(null);
		aProtocolCarModelTransactionEO.setDiscountType(null);
		aProtocolCarModelTransactionEO.setDealerRestMargin(null);
		aProtocolCarModelTransactionEO.setDealerRestMarginAmount(null);
		aProtocolCarModelTransactionEO.setCarModelComment(null);
		aProtocolCarModelTransactionEO.setPremiumComment(null);
		aProtocolCarModelTransactionEO.setDeleted(false);
		aProtocolCarModelTransactionEO.setOriginalChangeDate(null);
	}

	private String generateProtocolCarModelCode(BCcProtocolTransactionEO aProtocolTransactionEO) {
		BCcProtocolEO protocolEO = aProtocolTransactionEO.getProtocol();

		String protocolCarModelCode = protocolCoreService.generateProtocolCarModelCode(protocolEO.getProtocolId());
		return protocolCarModelCode;
	}

	/* Car model option assignment */

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT_DATA, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelOptionAssignmentDetailOTO getProtocolCarModelOptionAssignmentDetail(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);
		BCiCarModelEO carModelEO = carModelDAO.getCarModel(protocolCarModelContext.getCarModelIdent());
		BCcExternalCarLineEO externalCarLineEO = carModelTOResolver.resolveExternalCarLine(carModelEO);

		BCiProtocolCarModelFlatItemOTO protocolCarModelFlatItemOTO = protocolDAO.getProtocolCarModelItem(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getProtocolCarModelTransactionId(),
				aTransactionId);
		BCnPermissionLevel protocolCarModelOptionAssignmentDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelOptionAssignmentDataViewingPermissionLevel(
				sessionUser,
				aProtocolCarModelId);
		BCnPermissionLevel protocolCarModelOptionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelOptionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolCarModelId);

		BCcProtocolEO protocolEO = protocolCarModelContext.getProtocol();
		BCcCurrencyEO currencyEO = protocolEO.getMarket().getCurrency();

		BCiCarModelOptionAssignmentDetailOTO protocolCarModelOptionAssignmentDetailOTO = carModelOptionAssignmentTOResolver.getCarModelOptionAssignmentDetail(
				() -> startCarModelAssignmentTransaction(
						sessionUser,
						aTransactionId,
						protocolCarModelContext,
						BCnTransactionContext.PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT_LIST,
						(aSourceTransactionId, aCarModelAssignmentTransactionEO, aProtocolCarModelTransactionEO) -> {
							if (aProtocolCarModelTransactionEO != null) {
								List<BCcProtocolCarModelOptionTransactionEO> protocolCarModelOptionTransactionList = protocolDAO.getProtocolCarModelOptionTransactionList(
										aSourceTransactionId, null, aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId());

								for (BCcProtocolCarModelOptionTransactionEO protocolCarModelOptionTransactionEO : protocolCarModelOptionTransactionList) {
									createProtocolCarModelOptionTransaction(
											protocolCarModelOptionTransactionEO,
											null,
											aProtocolCarModelTransactionEO,
											aCarModelAssignmentTransactionEO);
								}
							}
						}),
				carModelEO,
				externalCarLineEO,
				protocolCarModelFlatItemOTO.getDiscountType(),
				protocolCarModelFlatItemOTO.getDiscount(),
				protocolCarModelFlatItemOTO.getDiscountAmount(),
				currencyEO.getCurrencySymbol(),
				protocolCarModelFlatItemOTO.getCarModelOptionCount(),
				protocolCarModelFlatItemOTO.getProtocolCarModelOptionCount(),
				protocolCarModelOptionAssignmentDataViewingPermissionLevel,
				protocolCarModelOptionAssignmentModificationPermissionLevel);

		return protocolCarModelOptionAssignmentDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT_DATA, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelOptionAssignmentBrowseViewOTO getProtocolCarModelOptionBrowseView(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);
		validateProtocolCarModelOptionAssignmentListTransaction(
				sessionUser,
				protocolCarModelContext,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId);

		BCcDateRange carModelOptionValidityRange = resolveCarModelOptionValidityRange(protocolCarModelContext);
		BigDecimal defaultProtocolCarModelOptionDiscount = resolveDefaultProtocolCarModelOptionDiscount(protocolCarModelContext);
		List<BCiCarModelOptionAssignmentFlatItemOTO> carModelOptionAssignmentFlatItemList = protocolDAO.getProtocolCarModelOptionAssignmentItemList(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getCarModelIdent(),
				carModelOptionValidityRange,
				defaultProtocolCarModelOptionDiscount,
				aCarModelOptionAssignmentTransactionId,
				aDataFilter);
		Long carModelOptionAssignmentFlatItemCount = protocolDAO.getProtocolCarModelOptionAssignmentItemCount(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getCarModelIdent(),
				carModelOptionValidityRange,
				defaultProtocolCarModelOptionDiscount,
				aCarModelOptionAssignmentTransactionId,
				aDataFilter);

		BCnPermissionLevel protocolCarModelOptionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelOptionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolCarModelId);

		BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = carModelOptionAssignmentTOResolver.resolveCarModelOptionAssignmentBrowseView(
				carModelOptionAssignmentFlatItemList,
				carModelOptionAssignmentFlatItemCount,
				protocolCarModelOptionAssignmentModificationPermissionLevel,
				BCnPermissionLevel.ENABLED);

		return carModelOptionAssignmentBrowseViewOTO;
	}

	private BCcDateRange resolveCarModelOptionValidityRange(BCcProtocolCarModelContext aProtocolCarModelContext) {

		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = aProtocolCarModelContext.getProtocolCarModelTransaction();

		Date protocolCarModelTransactionValidSince =
				protocolCarModelTransactionEO != null ? protocolCarModelTransactionEO.getValidSince() : null;
		Date protocolCarModelTransactionValidUntil =
				protocolCarModelTransactionEO != null ? protocolCarModelTransactionEO.getValidUntil() : null;

		BCcProtocolCarModelEO protocolCarModelEO = aProtocolCarModelContext.getProtocolCarModel();
		Date protocolCarModelValidSince =
				protocolCarModelEO != null ? protocolCarModelEO.getValidSince() : null;
		Date protocolCarModelValidUntil =
				protocolCarModelEO != null ? protocolCarModelEO.getValidUntil() : null;

		BCcProtocolEO protocolEO = aProtocolCarModelContext.getProtocol();

		BCcDateRange dateRange = BCcDateRange.of(
				BCsCommonUtils.coalesce(protocolCarModelTransactionValidSince, protocolCarModelValidSince, protocolEO.getValidSince()),
				BCsCommonUtils.coalesce(protocolCarModelTransactionValidUntil, protocolCarModelValidUntil, protocolEO.getValidUntil()));

		return dateRange;
	}

	private BigDecimal resolveDefaultProtocolCarModelOptionDiscount(BCcProtocolCarModelContext aProtocolCarModelContext) {
		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = aProtocolCarModelContext.getProtocolCarModelTransaction();
		BCcProtocolCarModelEO protocolCarModelEO = aProtocolCarModelContext.getProtocolCarModel();

		BigDecimal defaultDiscount;
		if (protocolCarModelTransactionEO != null) {
			defaultDiscount = BCnDiscountType.DISCOUNT_WITH_OPTIONS.equals(protocolCarModelTransactionEO.getDiscountType())
					? protocolCarModelTransactionEO.getDiscount()
					: BigDecimal.ZERO;
		}
		else {
			defaultDiscount = BCnDiscountType.DISCOUNT_WITH_OPTIONS.equals(protocolCarModelEO.getDiscountType())
					? protocolCarModelEO.getDiscount()
					: BigDecimal.ZERO;
		}
		return defaultDiscount;
	}

	private BCcProtocolCarModelOptionTransactionEO createProtocolCarModelOptionTransaction(
			BCcProtocolCarModelOptionTransactionEO aProtocolCarModelOptionTransactionEO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcTransactionEO aTransactionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolCarModelOptionTransactionEO newProtocolCarModelOptionTransactionEO = new BCcProtocolCarModelOptionTransactionEO();
		newProtocolCarModelOptionTransactionEO.setProtocolCarModel(
				aProtocolCarModelOptionTransactionEO.getProtocolCarModelOption() == null ? aProtocolCarModelEO : null);
		newProtocolCarModelOptionTransactionEO.setProtocolCarModelTransaction(
				aProtocolCarModelOptionTransactionEO.getProtocolCarModelOption() == null ? aProtocolCarModelTransactionEO : null);
		newProtocolCarModelOptionTransactionEO.setCarModelOption(aProtocolCarModelOptionTransactionEO.getCarModelOption());
		newProtocolCarModelOptionTransactionEO.setProtocolCarModelOption(aProtocolCarModelOptionTransactionEO.getProtocolCarModelOption());
		newProtocolCarModelOptionTransactionEO.setTransaction(aTransactionEO);
		newProtocolCarModelOptionTransactionEO.setSelected(aProtocolCarModelOptionTransactionEO.getSelected());
		newProtocolCarModelOptionTransactionEO.setDiscount(aProtocolCarModelOptionTransactionEO.getDiscount());
		newProtocolCarModelOptionTransactionEO.setDiscountAmount(aProtocolCarModelOptionTransactionEO.getDiscountAmount());
		newProtocolCarModelOptionTransactionEO.setDeleted(aProtocolCarModelOptionTransactionEO.isDeleted());
		newProtocolCarModelOptionTransactionEO.setOriginalChangeDate(aProtocolCarModelOptionTransactionEO.getOriginalChangeDate());

		protocolDAO.insertProtocolCarModelOptionTransaction(newProtocolCarModelOptionTransactionEO);
		return newProtocolCarModelOptionTransactionEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT_DATA, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolCarModelOptionGridConfiguration(
			BCcDataId aProtocolCarModelId,
			BCnProtocolCarModelOptionAssignmentGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT_DATA, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public String getProtocolCarModelOptionBrowseExportAsyncProcess(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolCarModelOptionBrowseExport(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aSessionUser session user
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelOptionAssignmentTransactionId the identifier of the car model option assignment transaction
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createProtocolCarModelOptionBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);

		validateProtocolCarModelOptionAssignmentListTransaction(
				aSessionUser,
				protocolCarModelContext,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId);
		BCcDateRange carModelOptionValidityRange = resolveCarModelOptionValidityRange(protocolCarModelContext);
		BigDecimal defaultProtocolCarModelOptionDiscount = resolveDefaultProtocolCarModelOptionDiscount(protocolCarModelContext);
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolCarModelOptionAssignmentItemList(
						protocolCarModelContext.getProtocolCarModelId(),
						protocolCarModelContext.getCarModelIdent(),
						carModelOptionValidityRange,
						defaultProtocolCarModelOptionDiscount,
						aCarModelOptionAssignmentTransactionId,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolCarModelOptionSelection(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			boolean aIsSelected,
			Long aChangeTimestamp) {

		return modifyProtocolCarModelOptionDiscount(
				aProtocolCarModelId,
				aCarModelOptionId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId,
				aIsSelected,
				null,
				null,
				aChangeTimestamp);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolCarModelOptionDiscount(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			BigDecimal aDiscount,
			Long aChangeTimestamp) {

		return modifyProtocolCarModelOptionDiscount(
				aProtocolCarModelId,
				aCarModelOptionId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId,
				null,
				aDiscount,
				null,
				aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolCarModelOptionDiscountAmount(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			BigDecimal aDiscountAmount,
			Long aChangeTimestamp) {

		return modifyProtocolCarModelOptionDiscount(
				aProtocolCarModelId,
				aCarModelOptionId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId,
				null,
				null,
				aDiscountAmount,
				aChangeTimestamp);
	}

	private BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolCarModelOptionDiscount(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			Boolean aIsSelected,
			BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO carModelOptionAssignmentTransactionEO = systemDAO.getTransaction(
				aCarModelOptionAssignmentTransactionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);

		validateProtocolCarModelOptionAssignmentListTransaction(
				sessionUser,
				protocolCarModelContext,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId);

		BCcProtocolCarModelOptionTransactionEO protocolCarModelOptionTransactionEO = protocolDAO.findProtocolCarModelOptionTransaction(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getProtocolCarModelTransactionId(),
				aCarModelOptionId,
				aCarModelOptionAssignmentTransactionId);

		BCcProtocolCarModelOptionEO protocolCarModelOptionEO =
				protocolCarModelContext.getProtocolCarModelId() != null
						? protocolDAO.findProtocolCarModelOption(protocolCarModelContext.getProtocolCarModelId(), aCarModelOptionId)
						: null;

		BigDecimal defaultProtocolCarModelOptionDiscount = resolveDefaultProtocolCarModelOptionDiscount(protocolCarModelContext);

		carModelOptionAssignmentTOResolver.modifyCarModelOptionDiscount(
				sessionUser,
				aCarModelOptionId,
				carModelOptionAssignmentTransactionEO,
				defaultProtocolCarModelOptionDiscount,
				null,
				aIsSelected,
				aDiscount,
				aDiscountAmount,
				aChangeTimestamp,
				protocolCarModelOptionEO, protocolCarModelOptionTransactionEO, createCarModelOptionAssignableTransactionCreateStrategy(
						protocolCarModelContext.getProtocolCarModel(),
						protocolCarModelContext.getProtocolCarModelTransaction()), protocolDAO::deleteProtocolCarModelOptionTransaction);

		BCiCarModelOptionAssignmentFlatItemOTO carModelOptionAssignmentFlatItemOTO = protocolDAO.getProtocolCarModelOptionAssignmentItem(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getCarModelIdent(),
				null,
				defaultProtocolCarModelOptionDiscount,
				aCarModelOptionAssignmentTransactionId,
				aCarModelOptionId);

		BCcDateRange carModelOptionValidityRange = resolveCarModelOptionValidityRange(protocolCarModelContext);
		Integer protocolCarModelOptionCount = carModelOptionAssignmentTOResolver.resolveCarModelOptionCount(
				(filter) -> protocolDAO.getProtocolCarModelOptionAssignmentItemCount(
						protocolCarModelContext.getProtocolCarModelId(),
						protocolCarModelContext.getCarModelIdent(),
						carModelOptionValidityRange,
						defaultProtocolCarModelOptionDiscount,
						aCarModelOptionAssignmentTransactionId,
						filter));

		BCnPermissionLevel protocolCarModelOptionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelOptionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolCarModelId);

		return carModelOptionAssignmentTOResolver.resolveCarModelOptionAssignmentModificationResult(
				carModelOptionAssignmentFlatItemOTO,
				protocolCarModelOptionCount,
				true,
				null,
				protocolCarModelOptionAssignmentModificationPermissionLevel);
	}

	private BCcProtocolCarModelOptionTransactionEO resolveNewProtocolCarModelOptionTransaction(
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO,
			BCcDataId aCarModelOptionId,
			BCcTransactionEO aCarModelOptionAssignmentTransactionEO,
			Boolean aIsSelected,
			BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			boolean aIsDeleted) {

		BCcProtocolCarModelOptionTransactionEO protocolCarModelOptionTransactionEO = carModelOptionAssignmentTOResolver.createCarModelOptionAssignableTransaction(
				aProtocolCarModelOptionEO,
				aCarModelOptionId,
				aCarModelOptionAssignmentTransactionEO,
				aIsSelected,
				aDiscount,
				aDiscountAmount,
				aIsDeleted, createCarModelOptionAssignableTransactionCreateStrategy(
						aProtocolCarModelContext.getProtocolCarModel(),
						aProtocolCarModelContext.getProtocolCarModelTransaction()));

		return protocolCarModelOptionTransactionEO;
	}

	private BCiCarModelOptionAssignmentTOResolver.BCiCarModelOptionAssignableTransactionCreateStrategy<BCcProtocolCarModelOptionTransactionEO> createCarModelOptionAssignableTransactionCreateStrategy(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		return new BCiCarModelOptionAssignmentTOResolver.BCiCarModelOptionAssignableTransactionCreateStrategy<>() {
			@Override
			public BCcProtocolCarModelOptionTransactionEO getNewCarModelOptionAssignableTransaction() {
				return new BCcProtocolCarModelOptionTransactionEO();
			}

			@Override
			public void fillContext(
					BCcProtocolCarModelOptionTransactionEO aCarModelOptionAssignableTransactionEO,
					boolean aIsContextSupported) {
				if (aIsContextSupported) {
					aCarModelOptionAssignableTransactionEO.setProtocolCarModelTransaction(aProtocolCarModelTransactionEO);
					aCarModelOptionAssignableTransactionEO.setProtocolCarModel(
							aProtocolCarModelTransactionEO == null ? aProtocolCarModelEO : null);
				}
				else {
					aCarModelOptionAssignableTransactionEO.setProtocolCarModel(null);
					aCarModelOptionAssignableTransactionEO.setProtocolCarModelTransaction(null);
				}
			}

			@Override
			public BCcProtocolCarModelOptionTransactionEO insertCarModelOptionAssignableTransaction(BCcProtocolCarModelOptionTransactionEO aCarModelOptionAssignableTransactionEO) {
				return protocolDAO.insertProtocolCarModelOptionTransaction(aCarModelOptionAssignableTransactionEO);
			}
		};
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolCarModelModificationResultOTO commitProtocolCarModelOptionAssignmentTransaction(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = modifyProtocolCarModelCarModelValue(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aDataFilter,
				(aProtocolCarModelContext, aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> commitProtocolCarModelOptionAssignmentTransaction(
						sessionUser,
						aCarModelOptionAssignmentTransactionId,
						aProtocolCarModelContext,
						aProtocolTransactionEO,
						aProtocolCarModelTransactionEO),
				null,
				true);
		return protocolCarModelModificationResultOTO;
	}

	private void commitProtocolCarModelOptionAssignmentTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcProtocolTransactionEO aProtocolTransactionEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO carModelOptionAssignmentTransactionEO = systemDAO.getTransaction(
				aCarModelOptionAssignmentTransactionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcTransactionEO transactionEO = aProtocolTransactionEO.getTransaction();
		BCcDataId transactionId = transactionEO.getTransactionId();

		validateProtocolCarModelOptionAssignmentListTransaction(
				aSessionUser,
				aProtocolCarModelContext,
				transactionId,
				aCarModelOptionAssignmentTransactionId);

		List<BCcProtocolCarModelOptionTransactionEO> originalProtocolCarModelOptionTransactionList = protocolDAO.getProtocolCarModelOptionTransactionList(
				transactionId, null, aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId());
		Map<BCcCarModelOptionEO, BCcProtocolCarModelOptionTransactionEO> protocolCarModelOptionTransactionMap = originalProtocolCarModelOptionTransactionList.stream()
				.collect(Collectors.toMap(this::resolveCarModelOption, e -> e));

		List<BCcProtocolCarModelOptionTransactionEO> protocolCarModelOptionTransactionList = protocolDAO.getProtocolCarModelOptionTransactionList(
				aCarModelOptionAssignmentTransactionId, null, null);

		for (BCcProtocolCarModelOptionTransactionEO sourceProtocolCarModelOptionTransactionEO : protocolCarModelOptionTransactionList) {
			BCcCarModelOptionEO carModelOptionEO = resolveCarModelOption(sourceProtocolCarModelOptionTransactionEO);

			BCcProtocolCarModelOptionTransactionEO protocolCarModelOptionTransactionEO = protocolCarModelOptionTransactionMap.remove(
					carModelOptionEO);

			if (protocolCarModelOptionTransactionEO == null) {
				createProtocolCarModelOptionTransaction(
						sourceProtocolCarModelOptionTransactionEO,
						null,
						aProtocolCarModelTransactionEO,
						transactionEO);
			}
			else {
				BCcProtocolCarModelOptionEO protocolCarModelOptionEO = protocolCarModelOptionTransactionEO.getProtocolCarModelOption();
				if (protocolCarModelOptionEO != null && !sourceProtocolCarModelOptionTransactionEO.isDeleted()
						&& BCsObjectUtils.objectsEqual(
						protocolCarModelOptionEO.getSelected(),
						sourceProtocolCarModelOptionTransactionEO.getSelected())
						&& BCsCommonUtils.bigDecimalsEqual(
						protocolCarModelOptionEO.getDiscount(),
						sourceProtocolCarModelOptionTransactionEO.getDiscount())
						&& BCsCommonUtils.bigDecimalsEqual(
						protocolCarModelOptionEO.getDiscountAmount(),
						sourceProtocolCarModelOptionTransactionEO.getDiscountAmount())) {

					protocolDAO.deleteProtocolCarModelOptionTransaction(protocolCarModelOptionTransactionEO);

				}
				else if (protocolCarModelOptionEO == null && sourceProtocolCarModelOptionTransactionEO.isDeleted()) {
					protocolDAO.deleteProtocolCarModelOptionTransaction(protocolCarModelOptionTransactionEO);
				}
				else {
					protocolCarModelOptionTransactionEO.setDeleted(sourceProtocolCarModelOptionTransactionEO.isDeleted());
					protocolCarModelOptionTransactionEO.setSelected(sourceProtocolCarModelOptionTransactionEO.getSelected());
					protocolCarModelOptionTransactionEO.setDiscount(sourceProtocolCarModelOptionTransactionEO.getDiscount());
					protocolCarModelOptionTransactionEO.setDiscountAmount(sourceProtocolCarModelOptionTransactionEO.getDiscountAmount());
				}
			}
		}

		protocolCarModelOptionTransactionMap.values().forEach(protocolDAO::deleteProtocolCarModelOptionTransaction);
		systemDAO.deleteTransaction(carModelOptionAssignmentTransactionEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public void rollbackProtocolCarModelOptionAssignmentTransaction(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO carModelOptionAssignmentTransactionEO = systemDAO.getTransaction(
				aCarModelOptionAssignmentTransactionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);

		validateProtocolCarModelOptionAssignmentListTransaction(
				sessionUser,
				protocolCarModelContext,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId);

		systemDAO.deleteTransaction(carModelOptionAssignmentTransactionEO);
	}

	private void validateProtocolCarModelOptionAssignmentListTransaction(
			BCiSessionUser aSessionUser,
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcDataId aProtocolCarModelTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId) {

		if (aCarModelOptionAssignmentTransactionId != null) {
			if (aProtocolCarModelTransactionId == null) {
				throw new IllegalArgumentException(
						"The identifier of a car model option assignment transaction is specified and the identifier of a protocol car model transaction is not specified!");
			}
			validateProtocolCarModelListTransaction(
					aSessionUser,
					aProtocolCarModelTransactionId,
					aProtocolCarModelContext.getProtocolId());
		}

		validateTransaction(
				aSessionUser,
				aCarModelOptionAssignmentTransactionId,
				BCnTransactionContext.PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT_LIST,
				aProtocolCarModelTransactionId,
				resolveCarModelAssignmentTransactionContextDataId(aProtocolCarModelContext));
	}

	/* Car model version assignment */

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT_DATA, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelVersionAssignmentDetailOTO getProtocolCarModelVersionAssignmentDetail(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);
		BCiCarModelEO carModelEO = carModelDAO.getCarModel(protocolCarModelContext.getCarModelIdent());
		BCcExternalCarLineEO externalCarLineEO = carModelTOResolver.resolveExternalCarLine(carModelEO);

		BCiProtocolCarModelFlatItemOTO protocolCarModelFlatItemOTO = protocolDAO.getProtocolCarModelItem(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getProtocolCarModelTransactionId(),
				aTransactionId);

		BCnPermissionLevel protocolCarModelVersionAssignmentDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelVersionAssignmentDataViewingPermissionLevel(
				sessionUser,
				aProtocolCarModelId);
		BCnPermissionLevel protocolCarModelVersionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelVersionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolCarModelId);

		BCiCarModelVersionAssignmentDetailOTO protocolRequestCarModelVersionAssignmentDetailOTO = carModelVersionAssignmentTOResolver.getProtocolRequestCarModelVersionAssignmentDetail(
				() -> startCarModelAssignmentTransaction(
						sessionUser,
						aTransactionId,
						protocolCarModelContext,
						BCnTransactionContext.PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT_LIST,
						(aSourceTransactionId, aCarModelAssignmentTransactionEO, aProtocolCarModelTransactionEO) -> {
							if (aProtocolCarModelTransactionEO != null) {
								List<BCcProtocolCarModelVersionTransactionEO> protocolCarModelVersionTransactionList =
										protocolDAO.getProtocolCarModelVersionTransactionList(
												aSourceTransactionId,
												null,
												aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId());

								for (BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO : protocolCarModelVersionTransactionList) {
									createProtocolCarModelVersionTransaction(
											protocolCarModelVersionTransactionEO,
											null,
											aProtocolCarModelTransactionEO,
											aCarModelAssignmentTransactionEO);
								}
							}
						}),
				carModelEO,
				externalCarLineEO,
				protocolCarModelFlatItemOTO.getCarModelVersionCount(),
				protocolCarModelFlatItemOTO.getCarCount(),
				protocolCarModelFlatItemOTO.getProtocolCarModelVersionCount(),
				protocolCarModelVersionAssignmentDataViewingPermissionLevel,
				protocolCarModelVersionAssignmentModificationPermissionLevel);

		return protocolRequestCarModelVersionAssignmentDetailOTO;
	}

	private BCcProtocolCarModelVersionTransactionEO createProtocolCarModelVersionTransaction(
			BCcProtocolCarModelVersionTransactionEO aProtocolCarModelVersionTransactionEO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcTransactionEO aTransactionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolCarModelVersionTransactionEO newProtocolCarModelVersionTransactionEO = new BCcProtocolCarModelVersionTransactionEO();
		newProtocolCarModelVersionTransactionEO.setProtocolCarModel(
				aProtocolCarModelVersionTransactionEO.getProtocolCarModelVersion() == null ? aProtocolCarModelEO : null);
		newProtocolCarModelVersionTransactionEO.setProtocolCarModelTransaction(
				aProtocolCarModelVersionTransactionEO.getProtocolCarModelVersion() == null ? aProtocolCarModelTransactionEO : null);
		newProtocolCarModelVersionTransactionEO.setCarModelVersion(aProtocolCarModelVersionTransactionEO.getCarModelVersion());
		newProtocolCarModelVersionTransactionEO.setProtocolCarModelVersion(aProtocolCarModelVersionTransactionEO.getProtocolCarModelVersion());
		newProtocolCarModelVersionTransactionEO.setTransaction(aTransactionEO);
		newProtocolCarModelVersionTransactionEO.setSelected(aProtocolCarModelVersionTransactionEO.getSelected());
		newProtocolCarModelVersionTransactionEO.setCarCount(aProtocolCarModelVersionTransactionEO.getCarCount());
		newProtocolCarModelVersionTransactionEO.setDeleted(aProtocolCarModelVersionTransactionEO.isDeleted());
		newProtocolCarModelVersionTransactionEO.setOriginalChangeDate(aProtocolCarModelVersionTransactionEO.getOriginalChangeDate());

		protocolDAO.insertProtocolCarModelVersionTransaction(newProtocolCarModelVersionTransactionEO);
		return newProtocolCarModelVersionTransactionEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT_DATA, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelVersionAssignmentBrowseViewOTO getProtocolCarModelVersionBrowseView(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);
		validateProtocolCarModelVersionAssignmentListTransaction(
				sessionUser,
				protocolCarModelContext,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId);

		List<BCiCarModelVersionAssignmentFlatItemOTO> carModelVersionAssignmentFlatItemList = protocolDAO.getProtocolCarModelVersionAssignmentItemList(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getCarModelIdent(),
				aCarModelVersionAssignmentTransactionId,
				aDataFilter);
		Long carModelVersionAssignmentFlatItemCount = protocolDAO.getProtocolCarModelVersionAssignmentItemCount(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getCarModelIdent(),
				aCarModelVersionAssignmentTransactionId,
				aDataFilter);

		BCiCarModelVersionAssignmentFlatItemOTO protocolCarModelVersionAssignmentSummaryItemOTO = protocolDAO.getProtocolCarModelVersionAssignmentSummaryItem(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getCarModelIdent(),
				aCarModelVersionAssignmentTransactionId,
				aDataFilter);

		BCnPermissionLevel protocolCarModelVersionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelVersionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolCarModelId);

		BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = carModelVersionAssignmentTOResolver.resolveCarModelVersionAssignmentBrowseView(
				carModelVersionAssignmentFlatItemList,
				carModelVersionAssignmentFlatItemCount,
				protocolCarModelVersionAssignmentSummaryItemOTO,
				protocolCarModelVersionAssignmentModificationPermissionLevel,
				BCnPermissionLevel.ENABLED);

		return carModelVersionAssignmentBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT_DATA, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolCarModelVersionGridConfiguration(
			BCcDataId aProtocolCarModelId,
			BCnProtocolCarModelVersionAssignmentGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, null);
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCiCarModelEO carModelEO = carModelDAO.getCarModel(protocolCarModelContext.getCarModelIdent());

		carModelVersionAssignmentTOResolver.modifyDefaultCarModelVersionAssignmentFilter(aGridConfiguration);
		modifyGridConfiguration(
				aGridConfiguration,
				null,
				carModelVersionAssignmentTOResolver.createCarModelVersionAssignmentGridExcludedFieldNameSet(carModelEO),
				null);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT_DATA, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public String getProtocolCarModelVersionBrowseExportAsyncProcess(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolCarModelVersionBrowseExport(
				sessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aSessionUser session user
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createProtocolCarModelVersionBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);

		validateProtocolCarModelVersionAssignmentListTransaction(
				aSessionUser,
				protocolCarModelContext,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolCarModelVersionAssignmentItemList(
						protocolCarModelContext.getProtocolCarModelId(),
						protocolCarModelContext.getCarModelIdent(),
						aCarModelVersionAssignmentTransactionId,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelVersionAssignmentModificationResultOTO modifyProtocolCarModelVersionSelection(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			boolean aIsSelected,
			Long aChangeTimestamp) {

		return modifyProtocolCarModelVersion(
				aProtocolCarModelId,
				aCarModelVersionId,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId,
				aIsSelected,
				null,
				aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelVersionAssignmentModificationResultOTO modifyProtocolCarModelVersionCarCount(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			Integer aCarCount,
			Long aChangeTimestamp) {

		return modifyProtocolCarModelVersion(
				aProtocolCarModelId,
				aCarModelVersionId,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId,
				null,
				aCarCount,
				aChangeTimestamp);
	}

	private BCiCarModelVersionAssignmentModificationResultOTO modifyProtocolCarModelVersion(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			Boolean aIsSelected,
			Integer aCarCount,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO carModelVersionAssignmentTransactionEO = systemDAO.getTransaction(
				aCarModelVersionAssignmentTransactionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);

		validateProtocolCarModelVersionAssignmentListTransaction(
				sessionUser,
				protocolCarModelContext,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId);

		BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO = protocolDAO.findProtocolCarModelVersionTransaction(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getProtocolCarModelTransactionId(),
				aCarModelVersionId,
				aCarModelVersionAssignmentTransactionId);

		BCcProtocolCarModelVersionEO protocolCarModelVersionEO =
				protocolCarModelContext.getProtocolCarModelId() != null
						? protocolDAO.findProtocolCarModelVersion(protocolCarModelContext.getProtocolCarModelId(), aCarModelVersionId)
						: null;

		carModelVersionAssignmentTOResolver.modifyCarModelVersionCount(
				sessionUser,
				aCarModelVersionId,
				carModelVersionAssignmentTransactionEO,
				aIsSelected,
				aCarCount,
				aChangeTimestamp,
				protocolCarModelVersionEO,
				protocolCarModelVersionTransactionEO,
				createCarModelVersionAssignableTransactionCreateStrategy(
						protocolCarModelContext.getProtocolCarModel(),
						protocolCarModelContext.getProtocolCarModelTransaction()),
				protocolDAO::deleteProtocolCarModelVersionTransaction);

		BCiCarModelVersionAssignmentFlatItemOTO carModelVersionAssignmentFlatItemOTO = protocolDAO.getProtocolCarModelVersionAssignmentItem(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getCarModelIdent(),
				aCarModelVersionAssignmentTransactionId,
				aCarModelVersionId);

		Integer protocolCarModelVersionCount = carModelVersionAssignmentTOResolver.resolveCarModelVersionCount(
				(filter) -> protocolDAO.getProtocolCarModelVersionAssignmentItemCount(
						protocolCarModelContext.getProtocolCarModelId(),
						protocolCarModelContext.getCarModelIdent(),
						aCarModelVersionAssignmentTransactionId,
						filter));

		BCnPermissionLevel protocolCarModelVersionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelVersionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolCarModelId);

		BCiCarModelVersionAssignmentFlatItemOTO protocolCarModelVersionAssignmentSummaryItemOTO = protocolDAO.getProtocolCarModelVersionAssignmentSummaryItem(
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getCarModelIdent(),
				aCarModelVersionAssignmentTransactionId,
				null);

		return carModelVersionAssignmentTOResolver.resolveCarModelVersionAssignmentModificationResult(
				carModelVersionAssignmentFlatItemOTO,
				protocolCarModelVersionAssignmentSummaryItemOTO,
				protocolCarModelVersionCount,
				true,
				null,
				protocolCarModelVersionAssignmentModificationPermissionLevel);
	}

	private BCcProtocolCarModelVersionTransactionEO resolveNewProtocolCarModelVersionTransaction(
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcProtocolCarModelVersionEO aProtocolCarModelVersionEO,
			BCcDataId aCarModelVersionId,
			BCcTransactionEO aCarModelVersionAssignmentTransactionEO,
			Boolean aIsSelected,
			Integer aCarCount,
			boolean aIsDeleted) {

		BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO = carModelVersionAssignmentTOResolver.createCarModelVersionAssignableTransaction(
				aProtocolCarModelVersionEO,
				aCarModelVersionId,
				aCarModelVersionAssignmentTransactionEO,
				aIsSelected,
				aCarCount,
				aIsDeleted,
				createCarModelVersionAssignableTransactionCreateStrategy(
						aProtocolCarModelContext.getProtocolCarModel(),
						aProtocolCarModelContext.getProtocolCarModelTransaction()));

		return protocolCarModelVersionTransactionEO;
	}

	private BCiCarModelVersionAssignmentTOResolver.BCiCarModelVersionAssignableTransactionCreateStrategy<BCcProtocolCarModelVersionTransactionEO> createCarModelVersionAssignableTransactionCreateStrategy(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		return new BCiCarModelVersionAssignmentTOResolver.BCiCarModelVersionAssignableTransactionCreateStrategy<>() {
			@Override
			public BCcProtocolCarModelVersionTransactionEO getNewCarModelVersionAssignableTransaction() {
				return new BCcProtocolCarModelVersionTransactionEO();
			}

			@Override
			public void fillContext(
					BCcProtocolCarModelVersionTransactionEO aCarModelVersionAssignableTransactionEO,
					boolean aIsContextSupported) {
				if (aIsContextSupported) {
					aCarModelVersionAssignableTransactionEO.setProtocolCarModelTransaction(aProtocolCarModelTransactionEO);
					aCarModelVersionAssignableTransactionEO.setProtocolCarModel(
							aProtocolCarModelTransactionEO == null ? aProtocolCarModelEO : null);
				}
				else {
					aCarModelVersionAssignableTransactionEO.setProtocolCarModel(null);
					aCarModelVersionAssignableTransactionEO.setProtocolCarModelTransaction(null);
				}
			}

			@Override
			public BCcProtocolCarModelVersionTransactionEO insertCarModelVersionAssignableTransaction(BCcProtocolCarModelVersionTransactionEO aCarModelVersionAssignableTransactionEO) {
				return protocolDAO.insertProtocolCarModelVersionTransaction(aCarModelVersionAssignableTransactionEO);
			}
		};
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolCarModelVersionAssignmentCommitResultOTO commitProtocolCarModelVersionAssignmentTransaction(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter,
			boolean aForceUpdate) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolCarModelVersionAssignmentCommitResultOTO protocolCarModelVersionAssignmentCommitResultOTO = getTransactionalModificationExecutor().executeModification(
				() -> executeProtocolCarModelVersionAssignmentTransactionCommit(
						sessionUser,
						aProtocolCarModelId,
						aTransactionId,
						aCarModelVersionAssignmentTransactionId,
						aChangeTimestamp,
						aDataFilter,
						aForceUpdate),
				aProtocolCarModelVersionAssignmentCommitResultOTO -> !aProtocolCarModelVersionAssignmentCommitResultOTO.isSuccess());

		return protocolCarModelVersionAssignmentCommitResultOTO;
	}

	private BCiProtocolCarModelVersionAssignmentCommitResultOTO executeProtocolCarModelVersionAssignmentTransactionCommit(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			Long aChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter,
			boolean aForceUpdate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCigdProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = modifyProtocolCarModelCarModelValue(
				aSessionUser,
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aDataFilter,
				(aProtocolCarModelContext, aProtocolTransactionEO, aProtocolCarModelTransactionEO) -> commitProtocolCarModelVersionAssignmentTransaction(
						aSessionUser,
						aCarModelVersionAssignmentTransactionId,
						aProtocolCarModelContext,
						aProtocolTransactionEO,
						aProtocolCarModelTransactionEO),
				null,
				true);

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);
		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = protocolCarModelContext.getProtocolCarModelTransaction();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolCarModelContext.getProtocol().getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

		Map<BCcDataId, BCcProtocolCarModelVersionEffectiveData> protocolCarModelVersionEffectiveDataMap = resolveProtocolCarModelVersionEffectiveDataMap(
				aTransactionId,
				protocolCarModelContext.getProtocolCarModelId(),
				protocolCarModelContext.getProtocolCarModelTransactionId(),
				protocolCarModelContext.getProtocolCarModel());

		BCiCarModelEO carModelEO = carModelDAO.getCarModel(protocolCarModelContext.getCarModelIdent());

		BCiProtocolCarModelVersionAssignmentCommitResultOTO protocolCarModelVersionAssignmentCommitResultOTO = carModelVersionAssignmentTOResolver.executeCarModelVersionAssignmentAfterCommit(
				aSessionUser,
				protocolCarModelModificationResultOTO,
				new BCcgdProtocolCarModelVersionAssignmentCommitResultOTO(),
				carModelEO,
				protocolTypeEO.isCarCountRequired(),
				protocolCarModelTransactionEO.getCarCount(),
				protocolCarModelVersionEffectiveDataMap.values(),
				(aProtocolCarModelModificationResultOTO, aCarCount) -> {

					BCcProtocolTransactionEO protocolTransactionEO = protocolDAO.getProtocolTransaction(
							protocolCarModelContext.getProtocolId(),
							aTransactionId);

					updateProtocolCarModelCount(
							protocolCarModelContext,
							protocolTransactionEO,
							protocolCarModelTransactionEO,
							aCarCount);

					BCiProtocolCarModelFlatItemOTO protocolCarModelItemOTO = protocolDAO.getProtocolCarModelItem(
							protocolCarModelContext.getProtocolCarModelId(),
							protocolCarModelContext.getProtocolCarModelTransactionId(),
							aTransactionId);

					BCiProtocolCarModelItemOTO currentCarModelItemOTO = convertProtocolCarModelItem(
							aSessionUser,
							protocolCarModelContext.getProtocol(),
							aTransactionId,
							protocolCarModelItemOTO);

					((BCigdProtocolCarModelModificationResultOTO) aProtocolCarModelModificationResultOTO).setCurrentProtocolCarModelItem(
							currentCarModelItemOTO);
				},
				(aProtocolCarModelVersionEffectiveData, aNewCarCount) -> updateProtocolCarModelVersionCarCount(
						protocolCarModelContext,
						aTransactionId,
						aProtocolCarModelVersionEffectiveData,
						aNewCarCount),
				aForceUpdate);

		return protocolCarModelVersionAssignmentCommitResultOTO;
	}

	private void updateProtocolCarModelVersionCarCount(
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcDataId aTransactionId,
			BCcProtocolCarModelVersionEffectiveData aProtocolCarModelVersionEffectiveData,
			Integer aProtocolCarModelVersionCarCount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO = aProtocolCarModelVersionEffectiveData.getProtocolCarModelVersionTransactionEO();
		BCcProtocolCarModelVersionEO protocolCarModelVersionEO = aProtocolCarModelVersionEffectiveData.getProtocolCarModelVersionEO();

		if (protocolCarModelVersionTransactionEO != null) {
			if (protocolCarModelVersionEO != null && Objects.equals(protocolCarModelVersionEO.getCarCount(), aProtocolCarModelVersionCarCount)) {
				protocolDAO.deleteProtocolCarModelVersionTransaction(protocolCarModelVersionTransactionEO);
			}
			else {
				protocolCarModelVersionTransactionEO.setSelected(true);
				protocolCarModelVersionTransactionEO.setDeleted(false);
				protocolCarModelVersionTransactionEO.setCarCount(aProtocolCarModelVersionCarCount);
			}
		}
		else if (protocolCarModelVersionEO != null) {
			if (!Objects.equals(protocolCarModelVersionEO.getCarCount(), aProtocolCarModelVersionCarCount)) {
				BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);

				resolveNewProtocolCarModelVersionTransaction(
						aProtocolCarModelContext,
						protocolCarModelVersionEO,
						protocolCarModelVersionEO.getCarModelVersion().getCarModelVersionId(),
						transactionEO,
						protocolCarModelVersionEO.getSelected(),
						aProtocolCarModelVersionCarCount,
						false);
			}
		}
		else if (aProtocolCarModelVersionCarCount != null) {
			if (aProtocolCarModelVersionEffectiveData.getCarModelVersionId() == null) {
				throw new IllegalStateException("Car model version can not be null!");
			}

			BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);
			resolveNewProtocolCarModelVersionTransaction(
					aProtocolCarModelContext,
					null,
					aProtocolCarModelVersionEffectiveData.getCarModelVersionId(),
					transactionEO,
					true,
					aProtocolCarModelVersionCarCount,
					false);
		}

	}

	private Map<BCcDataId, BCcProtocolCarModelVersionEffectiveData> resolveProtocolCarModelVersionEffectiveDataMap(
			BCcDataId aTransactionId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			BCcProtocolCarModelEO aProtocolCarModelEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProtocolCarModelVersionTransactionEO> protocolCarModelVersionTransactionList = protocolDAO.getProtocolCarModelVersionTransactionList(
				aTransactionId,
				aProtocolCarModelId,
				aProtocolCarModelTransactionId);

		Map<BCcDataId, BCcProtocolCarModelVersionEffectiveData> carModelVersionEffectiveDataMap = Stream.concat(
						protocolCarModelVersionTransactionList.stream().map(
								BCcProtocolCarModelVersionEffectiveData::new),
						(aProtocolCarModelEO != null
								? aProtocolCarModelEO.getProtocolCarModelVersionCollection().stream().map(
								BCcProtocolCarModelVersionEffectiveData::new) : Stream.empty()))
				.collect(Collectors.toMap(BCcProtocolCarModelVersionEffectiveData::getCarModelVersionId, e -> e, (aO, aO2) -> aO));

		return carModelVersionEffectiveDataMap;
	}

	private void commitProtocolCarModelVersionAssignmentTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcProtocolTransactionEO aProtocolTransactionEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO carModelVersionAssignmentTransactionEO = systemDAO.getTransaction(
				aCarModelVersionAssignmentTransactionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcTransactionEO transactionEO = aProtocolTransactionEO.getTransaction();
		BCcDataId transactionId = transactionEO.getTransactionId();

		validateProtocolCarModelVersionAssignmentListTransaction(
				aSessionUser,
				aProtocolCarModelContext,
				transactionId,
				aCarModelVersionAssignmentTransactionId);

		List<BCcProtocolCarModelVersionTransactionEO> originalProtocolCarModelVersionTransactionList = protocolDAO.getProtocolCarModelVersionTransactionList(
				transactionId, null, aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId());
		Map<BCcCarModelVersionEO, BCcProtocolCarModelVersionTransactionEO> protocolCarModelVersionTransactionMap = originalProtocolCarModelVersionTransactionList.stream()
				.collect(Collectors.toMap(this::resolveCarModelVersion, e -> e));

		List<BCcProtocolCarModelVersionTransactionEO> protocolCarModelVersionTransactionList = protocolDAO.getProtocolCarModelVersionTransactionList(
				aCarModelVersionAssignmentTransactionId, null, null);

		for (BCcProtocolCarModelVersionTransactionEO sourceProtocolCarModelVersionTransactionEO : protocolCarModelVersionTransactionList) {
			BCcCarModelVersionEO carModelVersionEO = resolveCarModelVersion(sourceProtocolCarModelVersionTransactionEO);

			BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO = protocolCarModelVersionTransactionMap.remove(
					carModelVersionEO);

			if (protocolCarModelVersionTransactionEO == null) {
				createProtocolCarModelVersionTransaction(
						sourceProtocolCarModelVersionTransactionEO,
						null,
						aProtocolCarModelTransactionEO,
						transactionEO);
			}
			else {
				BCcProtocolCarModelVersionEO protocolCarModelVersionEO = protocolCarModelVersionTransactionEO.getProtocolCarModelVersion();
				if (protocolCarModelVersionEO != null && !sourceProtocolCarModelVersionTransactionEO.isDeleted()
						&& (protocolCarModelVersionEO.getSelected() == sourceProtocolCarModelVersionTransactionEO.getSelected())
						&& Objects.equals(protocolCarModelVersionEO.getCarCount(), sourceProtocolCarModelVersionTransactionEO.getCarCount())) {
					protocolDAO.deleteProtocolCarModelVersionTransaction(protocolCarModelVersionTransactionEO);

				}
				else if (protocolCarModelVersionEO == null && sourceProtocolCarModelVersionTransactionEO.isDeleted()) {
					protocolDAO.deleteProtocolCarModelVersionTransaction(protocolCarModelVersionTransactionEO);
				}
				else {
					protocolCarModelVersionTransactionEO.setSelected(sourceProtocolCarModelVersionTransactionEO.getSelected());
					protocolCarModelVersionTransactionEO.setCarCount(sourceProtocolCarModelVersionTransactionEO.getCarCount());
					protocolCarModelVersionTransactionEO.setDeleted(sourceProtocolCarModelVersionTransactionEO.isDeleted());
				}
			}
		}

		protocolCarModelVersionTransactionMap.values().forEach(protocolDAO::deleteProtocolCarModelVersionTransaction);

		systemDAO.deleteTransaction(carModelVersionAssignmentTransactionEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public void rollbackProtocolCarModelVersionAssignmentTransaction(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO carModelVersionAssignmentTransactionEO = systemDAO.getTransaction(
				aCarModelVersionAssignmentTransactionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, aTransactionId);

		validateProtocolCarModelVersionAssignmentListTransaction(
				sessionUser,
				protocolCarModelContext,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId);

		systemDAO.deleteTransaction(carModelVersionAssignmentTransactionEO);
	}

	private void validateProtocolCarModelVersionAssignmentListTransaction(
			BCiSessionUser aSessionUser,
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCcDataId aProtocolCarModelTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId) {

		if (aCarModelVersionAssignmentTransactionId != null) {
			if (aProtocolCarModelTransactionId == null) {
				throw new IllegalArgumentException(
						"The identifier of a car model version assignment transaction is specified and the identifier of a protocol car model transaction is not specified!");
			}
			validateProtocolCarModelListTransaction(
					aSessionUser,
					aProtocolCarModelTransactionId,
					aProtocolCarModelContext.getProtocolId());
		}

		validateTransaction(
				aSessionUser,
				aCarModelVersionAssignmentTransactionId,
				BCnTransactionContext.PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT_LIST,
				aProtocolCarModelTransactionId,
				resolveCarModelAssignmentTransactionContextDataId(aProtocolCarModelContext));
	}

	private BCcProtocolCarModelContext resolveProtocolCarModelContext(BCcDataId aProtocolCarModelId, BCcDataId aTransactionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiProtocolCarModelDataId protocolCarModelDataId = protocolCoreService.decodeProtocolCarModelDataId(aProtocolCarModelId);

		BCcProtocolCarModelEO protocolCarModelEO;
		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO;
		BCcProtocolEO protocolEO;
		if (protocolCarModelDataId.isCompositeId()) {
			protocolCarModelEO = null;
			protocolCarModelTransactionEO = protocolDAO.getProtocolCarModelTransaction(
					protocolCarModelDataId.getProtocolCarModelTransactionId(),
					LockMode.NONE);
			protocolEO = protocolCarModelTransactionEO.getEffectiveProtocol();
		}
		else {
			protocolCarModelEO = protocolDAO.getProtocolCarModel(protocolCarModelDataId.getProtocolCarModelId(), LockMode.NONE);
			if (aTransactionId != null) {
				protocolCarModelTransactionEO = protocolDAO.findProtocolCarModelTransaction(
						protocolCarModelDataId.getProtocolCarModelId(),
						aTransactionId);
			}
			else {
				protocolCarModelTransactionEO = null;
			}
			protocolEO = protocolCarModelEO.getProtocol();
		}

		BCiCarModelIdent carModelIdent = protocolCoreService.resolveRelevantCarModel(protocolCarModelDataId, aTransactionId);

		return new BCcProtocolCarModelContext(protocolCarModelEO, protocolCarModelTransactionEO, protocolEO, carModelIdent);
	}

	private BCcTransactionEO startCarModelAssignmentTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCcProtocolCarModelContext aProtocolCarModelContext,
			BCnTransactionContext aTransactionContext,
			BCiCopyTransactionsConsumer aCopyTransactionsConsumer) {

		if (aTransactionId == null) {
			return null;
		}

		validateProtocolCarModelListTransaction(aSessionUser, aTransactionId, aProtocolCarModelContext.getProtocol().getProtocolId());

		BCcTransactionEO carModelAssignmentTransactionEO = createTransaction(
				aSessionUser,
				aTransactionContext,
				aTransactionId,
				resolveCarModelAssignmentTransactionContextDataId(aProtocolCarModelContext));

		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = aProtocolCarModelContext.getProtocolCarModelTransaction();

		aCopyTransactionsConsumer.accept(aTransactionId, carModelAssignmentTransactionEO, protocolCarModelTransactionEO);

		return carModelAssignmentTransactionEO;
	}

	private BCcDataId resolveCarModelAssignmentTransactionContextDataId(BCcProtocolCarModelContext aProtocolCarModelContext) {
		if (aProtocolCarModelContext.getProtocolCarModelTransactionId() != null) {
			return aProtocolCarModelContext.getProtocolCarModelTransactionId();
		}
		return aProtocolCarModelContext.getProtocolCarModelId();
	}

	private void validateProtocolCarModelListTransaction(BCiSessionUser aSessionUser, BCcDataId aTransactionId, BCcDataId aProtocolId) {
		validateTransaction(aSessionUser, aTransactionId, BCnTransactionContext.PROTOCOL_CAR_MODEL_LIST, null, aProtocolId);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_CAR_MODEL_PROFITABILITY_STUDY_DATA, paramName = PROTOCOL_CAR_MODEL_ID_PARAM_NAME)
	public BCiProfitabilityStudyCarModelDetailOTO getProfitabilityStudyCarModelDetail(BCcDataId aProtocolCarModelId) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcProtocolCarModelContext protocolCarModelContext = resolveProtocolCarModelContext(aProtocolCarModelId, null);

		BCcProtocolEO protocolEO = protocolCarModelContext.getProtocol();
		BCcProtocolCarModelEO protocolCarModelEO = protocolCarModelContext.getProtocolCarModel();
		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO =
				protocolCarModelEO != null ? protocolCarModelEO.getProfitabilityStudyCarModel() : null;

		BCiCarModelEO carModelEO = carModelDAO.getCarModel(protocolCarModelContext.getCarModelIdent());

		BCiProfitabilityStudyCarModelDetailOTO profitabilityStudyCarModelDetailOTO = profitabilityStudyTOHelper.fillProfitabilityStudyCarModelDetailOTO(
				new BCcgdProfitabilityStudyCarModelDetailOTO(), profitabilityStudyCarModelEO, carModelEO, protocolEO);

		return profitabilityStudyCarModelDetailOTO;
	}

	private interface BCiProtocolCarModelValueConsumer {
		void accept(
				BCcProtocolCarModelContext aProtocolCarModelContext,
				BCcProtocolTransactionEO aProtocolTransactionEO,
				BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO);
	}

	private interface BCiCopyTransactionsConsumer {
		void accept(
				BCcDataId aTransactionId,
				BCcTransactionEO aCarModelAssignmentTransactionEO,
				BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO);
	}

	private static final class BCcProtocolCarModelContext {
		private final BCcProtocolCarModelEO protocolCarModel;
		private final BCcProtocolCarModelTransactionEO protocolCarModelTransaction;
		private final BCcProtocolEO protocol;
		private final BCiCarModelIdent carModelIdent;

		BCcProtocolCarModelContext(
				BCcProtocolCarModelEO aProtocolCarModel,
				BCcProtocolCarModelTransactionEO aProtocolCarModelTransaction,
				BCcProtocolEO aProtocol,
				BCiCarModelIdent aCarModelIdent) {
			protocolCarModel = aProtocolCarModel;
			protocolCarModelTransaction = aProtocolCarModelTransaction;
			protocol = aProtocol;
			carModelIdent = aCarModelIdent;
		}

		public BCcProtocolCarModelEO getProtocolCarModel() {
			return protocolCarModel;
		}

		public BCcDataId getProtocolCarModelId() {
			return protocolCarModel != null ? protocolCarModel.getProtocolCarModelId() : null;
		}

		public BCcProtocolCarModelTransactionEO getProtocolCarModelTransaction() {
			return protocolCarModelTransaction;
		}

		public BCcDataId getProtocolCarModelTransactionId() {
			return protocolCarModelTransaction != null ? protocolCarModelTransaction.getProtocolCarModelTransactionId() : null;
		}

		public BCcProtocolEO getProtocol() {
			return protocol;
		}

		public BCcDataId getProtocolId() {
			return protocol.getProtocolId();
		}

		public BCiCarModelIdent getCarModelIdent() {
			return carModelIdent;
		}
	}

	private static class BCcProtocolCarModelVersionEffectiveData
			implements BCiCarModelVersionAssignmentTOResolver.BCiCarModelVersionEffectiveData {

		private final BCcProtocolCarModelVersionEO protocolCarModelVersionEO;
		private final BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO;
		private final BCcDataId carModelVersionId;

		private final Boolean isSelected;
		private final boolean isDeleted;
		private final Integer carCount;
		private final Date createDate;

		BCcProtocolCarModelVersionEffectiveData(BCcCarModelVersionEO aCarModelVersionEO) {
			this(null, null, aCarModelVersionEO);
		}

		BCcProtocolCarModelVersionEffectiveData(BCcProtocolCarModelVersionEO aProtocolCarModelVersionEO) {

			this(aProtocolCarModelVersionEO, null, null);
		}

		BCcProtocolCarModelVersionEffectiveData(BCcProtocolCarModelVersionTransactionEO aProtocolCarModelVersionTransactionEO) {
			this(null, aProtocolCarModelVersionTransactionEO, null);
		}

		private BCcProtocolCarModelVersionEffectiveData(
				BCcProtocolCarModelVersionEO aProtocolCarModelVersionEO,
				BCcProtocolCarModelVersionTransactionEO aProtocolCarModelVersionTransactionEO,
				BCcCarModelVersionEO aCarModelVersionEO) {

			if (aCarModelVersionEO != null) {
				if (aProtocolCarModelVersionEO != null || aProtocolCarModelVersionTransactionEO != null) {
					throw new IllegalArgumentException("Protocol EOs must be null");
				}
				protocolCarModelVersionEO = null;
				protocolCarModelVersionTransactionEO = null;

				carModelVersionId = aCarModelVersionEO.getCarModelVersionId();
				isSelected = false;
				carCount = null;
				createDate = null;
				isDeleted = false;
			}
			else {
				if ((aProtocolCarModelVersionEO == null) == (aProtocolCarModelVersionTransactionEO == null)) {
					throw new IllegalArgumentException("Only one protocol version EO can be not null");
				}

				if (aProtocolCarModelVersionTransactionEO != null) {
					protocolCarModelVersionTransactionEO = aProtocolCarModelVersionTransactionEO;
					protocolCarModelVersionEO = protocolCarModelVersionTransactionEO.getProtocolCarModelVersion();

					isSelected = protocolCarModelVersionTransactionEO.getSelected();
					isDeleted = protocolCarModelVersionTransactionEO.isDeleted();
					carCount = protocolCarModelVersionTransactionEO.getCarCount();
					createDate = null;
					carModelVersionId = protocolCarModelVersionEO != null
							? protocolCarModelVersionEO.getCarModelVersion().getCarModelVersionId()
							: protocolCarModelVersionTransactionEO.getCarModelVersion().getCarModelVersionId();
				}
				else {
					protocolCarModelVersionEO = aProtocolCarModelVersionEO;
					protocolCarModelVersionTransactionEO = null;

					carModelVersionId = protocolCarModelVersionEO.getCarModelVersion().getCarModelVersionId();
					isSelected = protocolCarModelVersionEO.getSelected();
					carCount = protocolCarModelVersionEO.getCarCount();
					createDate = protocolCarModelVersionEO.getCreateDate();
					isDeleted = false;
				}

			}
		}

		public BCcProtocolCarModelVersionEO getProtocolCarModelVersionEO() {
			return protocolCarModelVersionEO;
		}

		public BCcProtocolCarModelVersionTransactionEO getProtocolCarModelVersionTransactionEO() {
			return protocolCarModelVersionTransactionEO;
		}

		public BCcDataId getCarModelVersionId() {
			return carModelVersionId;
		}

		public Boolean isSelected() {
			return isSelected;
		}

		public Boolean getDeleted() {
			return isDeleted;
		}

		public Integer getCarCount() {
			return carCount;
		}

		public Date getCreateDate() {
			return createDate;
		}
	}
}
