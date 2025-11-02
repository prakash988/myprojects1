package com.bcpraha.prj.psafs.bl.common.to.mail;

import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;

/**
 * <p>
 * Title: {@link BCiCommonDynamicLocalizedMailDataOTO}
 * </p>
 * <p>
 * Description: Common dynamic localized mail data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.06.2023 15:46
 */
public interface BCiCommonDynamicLocalizedMailDataOTO extends BCiCommonLocalizedMailDataOTO {

	/**
	 * @return email type
	 */
	BCnEmailTemplateType getEmailTemplateType();

}
