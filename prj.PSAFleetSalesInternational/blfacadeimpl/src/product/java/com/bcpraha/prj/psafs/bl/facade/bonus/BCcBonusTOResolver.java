package com.bcpraha.prj.psafs.bl.facade.bonus;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCcgdBonusCarModelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCcgdBonusExclusionCustomerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCcgdBonusLevelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCcgdBonusProtocolReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCcgdBonusReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCcgdBonusReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusCarModelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusExclusionCustomerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusLevelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusProtocolReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCnBonusReportState;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarUtilizationExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcBonusTOResolver}
 * </p>
 * <p>
 * Description: Bonus TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.03.2022 15:13
 */
@Service
public class BCcBonusTOResolver extends BCcCommonTOResolver implements BCiBonusTOResolver {

	private static final BCnBonusState[] BONUS_REPORT_SUPPORTED_BONUS_STATES = {
			BCnBonusState.ACTIVE, BCnBonusState.RELEASED, BCnBonusState.EXPIRED
	};

	@Autowired
	private BCiBonusSecurityResolver bonusSecurityResolver;

	@Autowired
	private BCcBonusTOHelper bonusTOHelper;

	@Override
	public List<BCiBonusReportInfoItemOTO> resolveBonusReportInfoList(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			Date aValidSince,
			Date aValidUntil,
			Function<BCcDataId, Boolean> aBonusSelectionResolver) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiGeneralMarketMandantSecurityCondition bonusSecurityCondition = bonusSecurityResolver.resolveBonusSecurityCondition(
				aSessionUser,
				false);

		List<BCcBonusEO> bonusList = bonusDAO.getBonusList(
				bonusSecurityCondition.getMarketMandantCondition(),
				null,
				Set.of(aCustomerEO.getCustomerId()),
				null,
				null,
				BCcDateRange.of(null, aValidUntil),
				BCcDateRange.of(aValidSince, null),
				BONUS_REPORT_SUPPORTED_BONUS_STATES,
				Arrays.asList(BCnBonusRecipientType.CUSTOMER, BCnBonusRecipientType.LEASER),
				null,
				null);

		List<BCiBonusReportInfoItemOTO> bonusReportInfoList = bonusList.stream()
				.map(aBonusEO -> {

					Date maximalCustomerReportDocumentCreateDate = customerDAO.getMaximalCustomerReportDocumentCreatedAt(
							null,
							null,
							null,
							aBonusEO.getBonusId());
					BCnBonusReportState bonusReportState = BCnBonusReportState.NOT_GENERATED;
					if (maximalCustomerReportDocumentCreateDate != null) {
						bonusReportState = BCnBonusReportState.GENERATED;

						if (aBonusEO.getChangedAt().compareTo(maximalCustomerReportDocumentCreateDate) >= 0) {
							bonusReportState = BCnBonusReportState.OUTDATED;
						}
					}

					return bonusTOHelper.fillBonusReportInfoItemOTO(
							new BCcgdBonusReportInfoItemOTO(),
							aBonusEO,
							BCcDateRange.of(aBonusEO.getValidSince(), aBonusEO.getValidUntil()),
							bonusReportState,
							aBonusSelectionResolver.apply(aBonusEO.getBonusId()));
				})
				.collect(Collectors.toList());

		return bonusReportInfoList;
	}

	@Override
	public BCiBonusReportDataOTO resolveBonusReportData(
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportLocale,
			Locale aReportFormattingLocale,
			BCcBonusEO aBonusEO,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsFirstPage,
			String aCustomerCode) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		AtomicInteger order = new AtomicInteger(1);
		List<BCiBonusLevelReportItemOTO> bonusLevelList = aBonusEO.getBonusLevelCollection().stream()
				.sorted(Comparator.comparing(BCcBonusLevelEO::getVolumeFrom))
				.map(aBonusLevelEO -> {
					BCiBonusLevelReportItemOTO bonusLevelReportItemOTO = bonusTOHelper.fillBonusLevelReportItemOTO(
							new BCcgdBonusLevelReportItemOTO(),
							aBonusLevelEO,
							order.get());
					order.set(order.get() + 1);
					return bonusLevelReportItemOTO;
				})
				.collect(Collectors.toList());

		List<BCiBonusCarModelReportItemOTO> bonusCarModelList =
				BCnBonusType.RANGE.equals(aBonusEO.getBonusType()) || BCnBonusType.LUMP.equals(aBonusEO.getBonusType())
						? aBonusEO.getBonusCarModelCollection().stream()
						.map(aBonusCarModel -> bonusTOHelper.fillBonusCarModelReportItemOTO(
								new BCcgdBonusCarModelReportItemOTO(),
								aBonusCarModel.getCarModel()))
						.collect(Collectors.toList())
						: Collections.emptyList();

		List<BCiBonusProtocolReportItemOTO> bonusProtocolList = aBonusEO.getBonusProtocolCollection().stream()
				.map(aBonusProtocol -> bonusTOHelper.fillBonusProtocolReportItemOTO(new BCcgdBonusProtocolReportItemOTO(), aBonusProtocol, aReportLocale))
				.collect(Collectors.toList());

		BCcBonusCarUtilizationExclusionEO bonusExclusionUtilizationEO = null;
		BCcBonusExclusionEO bonusExclusionCarModelEO = null;
		BCcBonusExclusionEO bonusExclusionCustomerSubsidiaryEO = null;
		BCcBonusExclusionEO bonusExclusionLeaserEO = null;
		BCcBonusExclusionEO bonusExclusionCustomerEO = null;
		for (BCcBonusExclusionEO bonusExclusionEO : aBonusEO.getBonusExclusionCollection()) {
			BCnBonusExclusionConditionType bonusExclusionConditionType = bonusExclusionEO.getBonusExclusionConditionType();
			if (BCnBonusExclusionConditionType.UTILIZATION.equals(bonusExclusionConditionType)) {
				bonusExclusionUtilizationEO = bonusDAO.getBonusCarUtilizationExclusion(
						bonusExclusionEO.getBonusExclusionId(), LockMode.NONE);
			}
			else if (BCnBonusExclusionConditionType.CAR_MODEL.equals(bonusExclusionConditionType)) {
				bonusExclusionCarModelEO = bonusExclusionEO;
			}
			else if (BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY.equals(bonusExclusionConditionType)) {
				bonusExclusionCustomerSubsidiaryEO = bonusExclusionEO;
			}
			else if (BCnBonusExclusionConditionType.LEASER.equals(bonusExclusionConditionType)) {
				bonusExclusionLeaserEO = bonusExclusionEO;
			}
			else if (BCnBonusExclusionConditionType.CUSTOMER.equals(bonusExclusionConditionType)) {
				bonusExclusionCustomerEO = bonusExclusionEO;
			}
		}

		List<BCiBonusCarModelReportItemOTO> bonusExclusionCarModelList =
				bonusExclusionCarModelEO == null || !BCnBonusType.VOLUME.equals(aBonusEO.getBonusType()) ? Collections.emptyList()
						: bonusExclusionCarModelEO.getBonusExcludedCarModelCollection().stream()
								.map(aBonusExcludedCarModel -> bonusTOHelper.fillBonusCarModelReportItemOTO(
										new BCcgdBonusCarModelReportItemOTO(),
										aBonusExcludedCarModel.getCarModel()))
								.collect(Collectors.toList());

		List<BCiBonusExclusionCustomerReportItemOTO> bonusExclusionCustomerSubsidiaryList =
				bonusExclusionCustomerSubsidiaryEO == null
						? Collections.emptyList()
						: bonusExclusionCustomerSubsidiaryEO.getBonusExcludedCustomerCollection().stream()
								.map(aBonusExcludedCustomer -> bonusTOHelper.fillBonusExclusionCustomerReportItemOTO(
										new BCcgdBonusExclusionCustomerReportItemOTO(),
										aBonusExcludedCustomer))
								.collect(Collectors.toList());

		List<BCiBonusExclusionCustomerReportItemOTO> bonusExclusionLeaserList =
				bonusExclusionLeaserEO == null || !BCnBonusRecipientType.CUSTOMER.equals(aBonusEO.getBonusRecipientType()) ? Collections.emptyList()
						: bonusExclusionLeaserEO.getBonusExcludedCustomerCollection().stream()
								.map(aBonusExcludedCustomer -> bonusTOHelper.fillBonusExclusionCustomerReportItemOTO(
										new BCcgdBonusExclusionCustomerReportItemOTO(),
										aBonusExcludedCustomer))
								.collect(Collectors.toList());

		List<BCiBonusExclusionCustomerReportItemOTO> bonusExclusionCustomerList =
				bonusExclusionCustomerEO == null || !BCnBonusRecipientType.LEASER.equals(aBonusEO.getBonusRecipientType())
						|| aBonusEO.getTripartiteSalesInclusionType() == null
						? Collections.emptyList()
						: bonusExclusionCustomerEO.getBonusExcludedCustomerCollection().stream()
								.map(aBonusExcludedCustomer -> bonusTOHelper.fillBonusExclusionCustomerReportItemOTO(
										new BCcgdBonusExclusionCustomerReportItemOTO(),
										aBonusExcludedCustomer))
								.collect(Collectors.toList());

		return bonusTOHelper.fillBonusReportDataOTO(
				new BCcgdBonusReportDataOTO(),
				aTemplateMarketEO,
				aLanguageEO,
				aReportLocale,
				aReportFormattingLocale,
				aBonusEO,
				aValidSince,
				aValidUntil,
				aIsFirstPage,
				bonusLevelList,
				bonusCarModelList,
				bonusExclusionUtilizationEO,
				bonusExclusionCarModelEO,
				bonusExclusionCarModelList,
				bonusExclusionCustomerSubsidiaryEO,
				bonusExclusionCustomerSubsidiaryList,
				bonusExclusionLeaserEO,
				bonusExclusionLeaserList,
				bonusExclusionCustomerEO,
				bonusExclusionCustomerList,
				bonusProtocolList);
	}
}
