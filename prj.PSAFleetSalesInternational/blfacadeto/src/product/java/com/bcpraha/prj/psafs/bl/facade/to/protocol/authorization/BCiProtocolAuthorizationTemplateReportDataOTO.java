package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationTemplateReportDataOTO}
 * </p>
 * <p>
 * Description: protocol authorization template report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/20/2021 10:40 AM
 */
public interface BCiProtocolAuthorizationTemplateReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return market code
	 */
	@NotNull
	String getMarketCode();

	/**
	 * @return market name
	 */
	@NotNull
	String getMarketName();

	/**
	 * @return mandant
	 */
	@NotNull
	BCnMandant getMandant();

	/**
	 * @return protocol authorization level
	 */
	@NotNull
	BCnProtocolAuthorizationLevel getProtocolAuthorizationLevel();

	/**
	 * @return protocol behavior
	 */
	@NotNull
	BCnProtocolBehavior getProtocolBehavior();

	/**
	 * @return protocol authorization type
	 */
	@NotNull
	BCnProtocolAuthorizationType getProtocolAuthorizationType();

	/**
	 * @return currency symbol
	 */
	@NotNull
	String getCurrencySymbol();

	/**
	 * @return restriction type
	 */
	@NotNull
	BCnProtocolAuthorizationRestrictionType getRestrictionType();

	/**
	 * @return total report item
	 */
	@Valid
	BCiProtocolAuthorizationCarModelTemplateReportItemOTO getTotalTemplateReportItemOTO();

	/**
	 * @return promo code list
	 */
	@Valid
	@NotNull
	List<BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO> getPromoCodeList();

	/**
	 * @return report item list
	 */
	@Valid
	@NotNull
	List<BCiProtocolAuthorizationCarModelTemplateReportItemOTO> getProtocolAuthorizationCarModelTemplateReportItemList();
}
