package com.bcpraha.prj.psafs.bl.common.to.common;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiEmailSupportEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description: PSAFS email configuration template ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 11. 3. 2014 11:19:27
 */
@DisableValidation
public interface BCiEmailSupportEmailConfigurationTemplateITO extends BCiEmailConfigurationTemplateITO {

	/**
	 * @return link URL prefix
	 */
	String getLinkUrlPrefix();

	/**
	 * @return static URL prefix
	 */
	String getStaticUrlPrefix();

	/**
	 * @return Peugeot HTML template path
	 */
	String getPeugeotHtmlTemplatePath();

	/**
	 * @return Citroen HTML template path
	 */
	String getCitroenHtmlTemplatePath();

	/**
	 * @return DS HTML template path
	 */
	String getDsHtmlTemplatePath();

	/**
	 * @return Default body
	 */
	String getDefaultBody();
}
