package com.bcpraha.prj.sdsc.bl.core.common.mail;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.common.mail.BCigdEmailConfigurationITO;
import com.bcpraha.common.resmng.BCxResourceException;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.mail.BCcAbstractMailService;
import com.bcpraha.common.util.mail.BCiMailService;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcAbstractSeatdescMailService}
 * </p>
 * <p>
 * Description: Abstract Seatdesc mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @param <T>
 * @author jan.milota
 * @version $Rev$
 * @date 10. 3. 2014 11:06:46
 */
public abstract class BCcAbstractSeatdescMailService<T extends BCiOutputDataObject> extends BCcAbstractMailService<T> {

	@Autowired
	private BCiMailService mailService;

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	protected BCiMailService getMailService() {
		return this.mailService;
	}

	/**
	 * @return dao manager
	 */
	protected BCiDaoManager getDaoManager() {
		return daoManager;
	}

	protected String loadHtmlTemplateBody(String aHtmlTemplatePath) {
		String body = null;
		if (StringUtils.isNotEmpty(aHtmlTemplatePath)) {

			StringBuilder sb = new StringBuilder();
			InputStream is = null;
			try {
				is = BCsStreamUtils.loadStream(null, aHtmlTemplatePath, true);
				BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
				while (br.ready()) {
					sb.append(br.readLine());
				}
			}
			catch (IOException e) {
				throw new BCxResourceException("The HTML template could not have been loaded!");
			}
			finally {
				BCsStreamUtils.closeStream(is);
			}
			body = sb.toString();
		}

		return body;
	}

	protected String resolveHtmlTemplateBody(String aHtmlTemplatePath, Map<String, Object> aParameters) {

		String body = loadHtmlTemplateBody(aHtmlTemplatePath);

		if (aParameters != null) {
			body = super.applyParameters(body, aParameters);
		}

		return body;
	}

	protected void attachDocuments(BCiEmailConfigurationITO aEmailConfigurationITO, BCiDocumentOTO... aDocuments) {

		BCigdEmailConfigurationITO emailConfigurationITO = (BCigdEmailConfigurationITO) aEmailConfigurationITO;

		List<BCiDocumentITO> documentList = null;

		if (aDocuments != null && aDocuments.length > 0) {
			documentList = Stream.of(aDocuments).map(e -> {
				BCcgdDocumentITO documentITO = new BCcgdDocumentITO();
				BCsBeanUtils.copyObjectProperties(documentITO, e);
				return documentITO;
			}).collect(Collectors.toList());
		}

		emailConfigurationITO.setAttachments(documentList);

	}
}
