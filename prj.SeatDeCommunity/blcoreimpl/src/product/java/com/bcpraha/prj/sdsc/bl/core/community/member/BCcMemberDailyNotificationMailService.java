package com.bcpraha.prj.sdsc.bl.core.community.member;

import java.util.Calendar;
import java.util.Date;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberDailyNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberNotificationMailDataOTO;

/**
 * <p>
 * Title: {@link BCcMemberDailyNotificationMailService}
 * </p>
 * <p>
 * Description: Member daily notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19. 12. 2016 14:38:10
 * @version $Rev$
 */
@Service
public class BCcMemberDailyNotificationMailService extends BCcMemberNotificationMailService implements BCiMemberDailyNotificationMailService {

	@Autowired
	private BCiMemberDailyNotificationEmailConfigurationTemplateITO memberDailyNotificationEmailConfigurationTemplateITO;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiMemberNotificationMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiMemberNotificationMailDataOTO aData) {
		validateDateTimeInterval(aData);

		Map<String, Object> bodyParameters = super.initializeBodyParameters(aData);

		String day = BCsCommonUtils.formatShortDate(
				aData.getStartDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		bodyParameters.put("DAY", day);
		bodyParameters.put("USER_NAME", aData.getUserName());

		String body = super.resolveHtmlTemplateBody(memberDailyNotificationEmailConfigurationTemplateITO.getHtmlTemplatePath(), bodyParameters);

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("DAY", day);
		parameters.put("BODY", body);
		parameters.put("TO", aData.getTo());

		return parameters;
	}

	@Override
	protected void validateDateTimeInterval(BCiMemberNotificationMailDataOTO aData) {
		super.validateDateTimeInterval(aData);

		Date startDate = aData.getStartDate();
		Date endDate = aData.getEndDate();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		calendar.setTime(startDate);

		Date expectedStartDate = BCsDateTimeUtils.getStartOfDay(calendar);
		Date expectedEndDate = BCsDateTimeUtils.getEndOfDay(calendar);

		if (!BCsObjectUtils.objectsEqual(expectedStartDate, startDate) || !BCsObjectUtils.objectsEqual(expectedEndDate, endDate)) {
			throw new BCxInvalidDataException("Invalid date time interval.");
		}

	}

	@Override
	protected BCiMemberNotificationEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return memberDailyNotificationEmailConfigurationTemplateITO;
	}

}
