package com.bcpraha.prj.hdsm.common.to.anfrage.email;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.prj.hdsm.common.to.common.BCiSdpEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiAnfrageEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author hp
 * @date 22-08-2023 11:03
 */
@DisableValidation
public interface BCiAnfrageEmailConfigurationTemplateITO extends BCiSdpEmailConfigurationTemplateITO {

	/**
	 * @return email address for email notifications of Hyundai department
	 */
	String getHyundaiAddress();

	/**
	 * @return email subject for the Anfrage change of the type FREIGABE
	 */
	String getSubjectFreigabe();

	/**
	 * @return email body for the Anfrage change of the type FREIGABE
	 */
	String getBodyFreigabe();

	/**
	 * @return email subject for the Anfrage change of the type ABLEHNUNG
	 */
	String getSubjectAblehnung();

	/**
	 * @return email body for the Anfrage change of the type ABLEHNUNG
	 */
	String getBodyAblehnung();

	/**
	 * @return email subject for the Anfrage change of the type GELOESCHT
	 */
	String getSubjectGeloescht();

	/**
	 * @return email body for the Anfrage change of the type GELOESCHT
	 */
	String getBodyGeloescht();

	/**
	 * @return email subject for the Anfrage change of the type UMGESETZT
	 */
	String getSubjectUmgesetzt();

	/**
	 * @return email body for the Anfrage change of the type UMGESETZT
	 */
	String getBodyUmgesetzt();

}
