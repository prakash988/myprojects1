package com.bcpraha.prj.sdsc.bl.core.community.member;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.to.community.activity.BCiCommunityActivityMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberContactMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.core.common.mail.BCcAbstractSeatdescMailService;

/**
 * <p>
 * Title: {@link BCcMemberNotificationMailService}
 * </p>
 * <p>
 * Description: Member notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 8. 12. 2016 10:54:25
 */
public abstract class BCcMemberNotificationMailService extends BCcAbstractSeatdescMailService<BCiMemberNotificationMailDataOTO>
		implements BCiMemberNotificationMailService {

	@Override
	protected Map<String, Object> initializeParameters(BCiMemberNotificationMailDataOTO aData) {
		Locale locale = BCsCommonUtils.resolveLocale(LocaleContextHolder.getLocale(), aData.getDepartment());
		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put(
				"APPLICATION_NAME",
				BCsLocalizator.getText(BCrgSDSCBundle.CORE_EMAIL_APPLICATIONNAME, locale));

		return parameters;
	}

	protected Map<String, Object> initializeBodyParameters(BCiMemberNotificationMailDataOTO aData) {

		BCiMemberNotificationEmailConfigurationTemplateITO emailConfigurationTemplate = getEmailConfigurationTemplate();

		Locale locale = BCsCommonUtils.resolveLocale(LocaleContextHolder.getLocale(), aData.getDepartment());

		Map<String, Object> bodyParams = new HashMap<>();

		bodyParams.put(
				"APPLICATION_NAME",
				BCsLocalizator.getText(BCrgSDSCBundle.CORE_EMAIL_APPLICATIONNAME, locale));
		bodyParams.put(
				"SIGNATURE",
				BCsLocalizator.getText(BCrgSDSCBundle.CORE_COMMUNITY_MEMBER_NOTIFICATION_SIGNATURE, locale));

		List<BCiMemberContactMailDataOTO> memberContactList = aData.getMemberContactList();
		if (!memberContactList.isEmpty()) {
			String contacts = resolveMemberContactMailList(memberContactList);

			bodyParams.put("CONTACT_HEADER", emailConfigurationTemplate.getContactHeader());
			bodyParams.put("CONTACTS", contacts);
		}
		else {
			bodyParams.put("CONTACT_HEADER", "");
			bodyParams.put("CONTACTS", "");
		}

		List<BCiCommunityActivityMailDataOTO> communityActivityList = aData.getCommunityActivityList();
		if (!communityActivityList.isEmpty()) {
			String activities = resolveActivityList(emailConfigurationTemplate.getActivityTemplate(), communityActivityList);

			bodyParams.put("ACTIVITY_HEADER", emailConfigurationTemplate.getActivityHeader());
			bodyParams.put("ACTIVITIES", activities);
		}
		else {
			bodyParams.put("ACTIVITY_HEADER", null);
			bodyParams.put("ACTIVITIES", null);
		}

		return bodyParams;
	}

	private String resolveMemberContactMailList(List<BCiMemberContactMailDataOTO> aMemberContactList) {
		BCiMemberNotificationEmailConfigurationTemplateITO emailConfigurationTemplate = getEmailConfigurationTemplate();

		StringBuilder sb = new StringBuilder();
		for (BCiMemberContactMailDataOTO memberContactMailDataOTO : aMemberContactList) {
			switch (memberContactMailDataOTO.getMemberContactState()) {
			case INCOMING_REQUEST:
				appendMemberContactMailList(sb, emailConfigurationTemplate.getIncomingRequestTemplate(), memberContactMailDataOTO);
				break;
			case OUTGOING_REQUEST:
				appendMemberContactMailList(sb, emailConfigurationTemplate.getOutgoingRequestTemplate(), memberContactMailDataOTO);
				break;
			case ACCEPTED:
				if (memberContactMailDataOTO.isIncomingRequest()) {
					appendMemberContactMailList(sb, emailConfigurationTemplate.getAcceptedIncomingRequestTemplate(), memberContactMailDataOTO);
				}
				else {
					appendMemberContactMailList(sb, emailConfigurationTemplate.getAcceptedOutgoingRequestTemplate(), memberContactMailDataOTO);
				}
				break;
			case REFUSED:
				if (memberContactMailDataOTO.isIncomingRequest()) {
					appendMemberContactMailList(sb, emailConfigurationTemplate.getDeclinedIncomingRequestTemplate(), memberContactMailDataOTO);
				}
				else {
					appendMemberContactMailList(sb, emailConfigurationTemplate.getDeclinedOutgoingRequestTemplate(), memberContactMailDataOTO);
				}
				break;
			default:
				break;
			}
		}

		return sb.toString();
	}

	private String resolveActivityList(String aTemplate, List<BCiCommunityActivityMailDataOTO> aCommunityActivityList) {

		StringBuilder sb = new StringBuilder();
		for (BCiCommunityActivityMailDataOTO communityActivityMailDataOTO : aCommunityActivityList) {
			Map<String, Object> params = new HashMap<>();
			String date = BCsCommonUtils.formatShortDateAndTime(
					communityActivityMailDataOTO.getActivityAt(),
					LocaleContextHolder.getTimeZone(),
					LocaleContextHolder.getLocale());

			params.put("DATE", date);
			params.put("TEXT", communityActivityMailDataOTO.getText());

			String result = super.applyParameters(aTemplate, params);
			sb.append(result);
		}

		return sb.toString();
	}

	private void appendMemberContactMailList(
			StringBuilder aStringBuilder,
			String aTemplate,
			BCiMemberContactMailDataOTO aMemberContactMailDataOTO) {

		Map<String, Object> params = new HashMap<>();
		String date = BCsCommonUtils.formatShortDateAndTime(
				aMemberContactMailDataOTO.getDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		params.put("USER_NAME", aMemberContactMailDataOTO.getUserName());
		params.put("DATE", date);

		String result = super.applyParameters(aTemplate, params);
		aStringBuilder.append(result);

	}

	protected void validateDateTimeInterval(BCiMemberNotificationMailDataOTO aData) {
		Date startDate = aData.getStartDate();
		Date endDate = aData.getEndDate();

		if (startDate == null || endDate == null || endDate.before(startDate)) {
			throw new BCxInvalidDataException("Invalid date time interval.");
		}

	}

	/**
	 * @return email configuration template
	 */
	@Override
	protected abstract BCiMemberNotificationEmailConfigurationTemplateITO getEmailConfigurationTemplate();

}
