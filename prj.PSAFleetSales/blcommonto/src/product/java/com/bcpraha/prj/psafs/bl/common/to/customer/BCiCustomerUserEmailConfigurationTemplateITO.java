package com.bcpraha.prj.psafs.bl.common.to.customer;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiCustomerUserEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description: Customer user mail configuration template
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 15.11.2015 15:11:39
 * @version $Rev$
 */
@DisableValidation
public interface BCiCustomerUserEmailConfigurationTemplateITO extends BCiEmailConfigurationTemplateITO {

	/**
	 * @return link URL 
	 */
	String getLinkUrl();
	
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

}
