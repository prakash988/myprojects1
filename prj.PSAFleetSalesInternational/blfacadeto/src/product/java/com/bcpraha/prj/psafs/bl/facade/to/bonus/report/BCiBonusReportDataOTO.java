package com.bcpraha.prj.psafs.bl.facade.to.bonus.report;

import java.util.List;

import com.bcpraha.prj.psafs.bl.facade.to.common.BCiCommonLocalizedReportDataOTO;

/**
 * <p>
 * Title: {@link BCiBonusReportDataOTO}
 * </p>
 * <p>
 * Description: bonus report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/24/2022 10:19 AM
 */
public interface BCiBonusReportDataOTO extends BCiCommonLocalizedReportDataOTO {

	/**
	 * @return the is first page
	 */
	Boolean getIsFirstPage();

	/**
	 * @return the formatted valid since date
	 */
	String getValidSinceValue();

	/**
	 * @return the formatted valid until date
	 */
	String getValidUntilValue();

	/**
	 * @return the bonus name
	 */
	String getBonusName();

	/**
	 * @return the bonus type
	 */
	String getBonusType();

	/**
	 * @return the formatted bonus valid since date
	 */
	String getBonusValidSinceValue();

	/**
	 * @return the formatted bonus valid until date
	 */
	String getBonusValidUntilValue();

	/**
	 * @return the bonus recipient type
	 */
	String getBonusRecipientType();

	/**
	 * @return bonus protocol list
	 */
	List<BCiBonusProtocolReportItemOTO> getBonusProtocolList();

	/**
	 * @return the bonus calculation type
	 */
	String getBonusCalculationType();

	/**
	 * @return the reference date type
	 */
	String getReferenceDateType();

	/**
	 * @return the total target volume
	 */
	Integer getTotalTargetVolume();

	/**
	 * @return the bonus payment schedule type
	 */
	String getBonusPaymentScheduleType();

	/**
	 * @return the bonus tripartite sales inclusion type
	 */
	String getBonusTripartiteSalesInclusionType();

	/**
	 * @return currency symbol
	 */
	String getCurrencySymbol();

	/**
	 * @return bonus level list
	 */
	List<BCiBonusLevelReportItemOTO> getBonusLevelList();

	/**
	 * @return bonus car model list
	 */
	List<BCiBonusCarModelReportItemOTO> getBonusCarModelList();

	/**
	 * @return the formatted exclusion utilization type
	 */
	String getExclusionUtilizationType();

	/**
	 * @return the formatted exclusion utilization valid since date
	 */
	String getExclusionUtilizationValidSinceValue();

	/**
	 * @return the formatted exclusion utilization valid until date
	 */
	String getExclusionUtilizationValidUntilValue();

	/**
	 * @return the formatted exclusion car model type
	 */
	String getExclusionCarModelType();

	/**
	 * @return the formatted exclusion car model valid since date
	 */
	String getExclusionCarModelValidSinceValue();

	/**
	 * @return the formatted exclusion car model valid until date
	 */
	String getExclusionCarModelValidUntilValue();

	/**
	 * @return bonus exclusion car model list
	 */
	List<BCiBonusCarModelReportItemOTO> getBonusExclusionCarModelList();

	/**
	 * @return the formatted exclusion customer subsidiary type
	 */
	String getExclusionCustomerSubsidiaryType();

	/**
	 * @return the formatted exclusion customer subsidiary valid since date
	 */
	String getExclusionCustomerSubsidiaryValidSinceValue();

	/**
	 * @return the formatted exclusion customer subsidiary valid until date
	 */
	String getExclusionCustomerSubsidiaryValidUntilValue();

	/**
	 * @return bonus exclusion customer subsidiary list
	 */
	List<BCiBonusExclusionCustomerReportItemOTO> getBonusExclusionCustomerSubsidiaryList();

	/**
	 * @return the formatted exclusion leaser type
	 */
	String getExclusionLeaserType();

	/**
	 * @return the formatted exclusion leaser valid since date
	 */
	String getExclusionLeaserValidSinceValue();

	/**
	 * @return the formatted exclusion leaser valid until date
	 */
	String getExclusionLeaserValidUntilValue();

	/**
	 * @return bonus exclusion leaser list
	 */
	List<BCiBonusExclusionCustomerReportItemOTO> getBonusExclusionLeaserList();

	/**
	 * @return the formatted exclusion customer type
	 */
	String getExclusionCustomerType();

	/**
	 * @return the formatted exclusion customer valid since date
	 */
	String getExclusionCustomerValidSinceValue();

	/**
	 * @return the formatted exclusion customer valid until date
	 */
	String getExclusionCustomerValidUntilValue();

	/**
	 * @return bonus exclusion customer list
	 */
	List<BCiBonusExclusionCustomerReportItemOTO> getBonusExclusionCustomerList();

	/**
	 * @return fore color
	 */
	String getForeColor();

	/**
	 * @return back color
	 */
	String getBackColor();
}
