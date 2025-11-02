package com.bcpraha.prj.sdsc.bl.core.community.gallery;

import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCcgdEmailConfigurationOTO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationOTO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.to.community.gallery.BCiGalleryComplaintMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.gallery.BCiGalleryMediaComplaintEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.core.common.mail.BCcAbstractSeatdescMailService;

/**
 * <p>
 * Title: {@link BCcGalleryComplaintMailService}
 * </p>
 * <p>
 * Description: Gallery complaint mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 4/24/2019 9:37 AM
 */
@Service
public class BCcGalleryComplaintMailService extends BCcAbstractSeatdescMailService<BCiGalleryComplaintMailDataOTO>
		implements BCiGalleryComplaintMailService {

	@Autowired
	private BCiGalleryMediaComplaintEmailConfigurationTemplateITO galleryMediaComplaintEmailConfigurationTemplateITO;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiGalleryComplaintMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected BCiEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return galleryMediaComplaintEmailConfigurationTemplateITO;
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiGalleryComplaintMailDataOTO aData) {

		Locale locale = BCsCommonUtils.resolveLocale(LocaleContextHolder.getLocale(), aData.getDepartment());

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put(
				"APPLICATION_NAME",
				BCsLocalizator.getText(BCrgSDSCBundle.CORE_EMAIL_APPLICATIONNAME, locale));
		parameters.put("URL", aData.getUrl());

		return parameters;
	}

	@Override
	public BCiEmailConfigurationOTO prepareEmailConfiguration(BCiGalleryComplaintMailDataOTO aGalleryMediaComplaintMailDataOTO) {

		BCiEmailConfigurationTO emailConfigurationTO = super.doPrepareEmailConfiguration(aGalleryMediaComplaintMailDataOTO);

		BCiEmailConfigurationOTO emailConfigurationOTO = BCsBeanUtils.copyObjectProperties(
				BCcgdEmailConfigurationOTO.class,
				emailConfigurationTO);

		return emailConfigurationOTO;
	}
}
