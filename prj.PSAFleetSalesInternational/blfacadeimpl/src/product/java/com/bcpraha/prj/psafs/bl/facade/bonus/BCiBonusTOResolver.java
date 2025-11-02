package com.bcpraha.prj.psafs.bl.facade.bonus;

import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportInfoItemOTO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCiBonusTOResolver}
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
 * @date 18.03.2022 15:12
 */
public interface BCiBonusTOResolver {

	/**
	 * Resolves bonus report info list
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerEO customer EO
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aBonusSelectionResolver resolves if bonus is selected
	 * @return bonus report info list
	 */
	List<BCiBonusReportInfoItemOTO> resolveBonusReportInfoList(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			Date aValidSince,
			Date aValidUntil,
			Function<BCcDataId, Boolean> aBonusSelectionResolver);

	/**
	 * Resolves protocol report data
	 *
	 * @param aTemplateMarketEO the template market
	 * @param aLanguageEO preferred language
	 * @param aReportLocale the report locale
	 * @param aReportFormattingLocale the report formatting locale
	 * @param aBonusEO bonus EO
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aIsFirstPage is first page
	 * @param aCustomerCode customer code
	 * @return the protocol report data
	 */
	BCiBonusReportDataOTO resolveBonusReportData(
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportLocale,
			Locale aReportFormattingLocale,
			BCcBonusEO aBonusEO,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsFirstPage,
			String aCustomerCode);

}
