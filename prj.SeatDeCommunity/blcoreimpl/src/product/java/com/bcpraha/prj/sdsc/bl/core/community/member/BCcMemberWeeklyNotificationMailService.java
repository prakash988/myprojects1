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
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberWeeklyNotificationEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCcMemberWeeklyNotificationMailService}
 * </p>
 * <p>
 * Description: Member weekly notification mail service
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
 * @date 20. 12. 2016 10:05:54
 */
@Service
public class BCcMemberWeeklyNotificationMailService extends BCcMemberNotificationMailService
		implements BCiMemberWeeklyNotificationMailService {

	@Autowired
	private BCiMemberWeeklyNotificationEmailConfigurationTemplateITO memberWeeklyNotificationEmailConfigurationTemplateITO;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiMemberNotificationMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiMemberNotificationMailDataOTO aData) {
		validateDateTimeInterval(aData);

		Map<String, Object> bodyParameters = super.initializeBodyParameters(aData);

		String startDate = BCsCommonUtils.formatShortDate(
				aData.getStartDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		String endDate = BCsCommonUtils.formatShortDate(
				aData.getEndDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		int week = BCsCommonUtils.resolveWeek(aData.getStartDate(), LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());

		bodyParameters.put("START_DATE", startDate);
		bodyParameters.put("END_DATE", endDate);
		bodyParameters.put("WEEK", week);
		bodyParameters.put("USER_NAME", aData.getUserName());

		String body = super.resolveHtmlTemplateBody(
				memberWeeklyNotificationEmailConfigurationTemplateITO.getHtmlTemplatePath(),
				bodyParameters);

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("START_DATE", startDate);
		parameters.put("END_DATE", endDate);
		parameters.put("WEEK", week);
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
		int firstDayOfWeek = calendar.getFirstDayOfWeek();

		calendar.setTime(startDate);
		calendar.set(Calendar.DAY_OF_WEEK, firstDayOfWeek);
		Date expectedStartDate = BCsDateTimeUtils.getStartOfDay(calendar);

		calendar.set(Calendar.DAY_OF_WEEK, (firstDayOfWeek + 7) / 7);
		Date expectedEndDate = BCsDateTimeUtils.getEndOfDay(calendar);

		if (!BCsObjectUtils.objectsEqual(expectedStartDate, startDate) || !BCsObjectUtils.objectsEqual(expectedEndDate, endDate)) {
			throw new BCxInvalidDataException("Invalid date time interval.");
		}

	}

	@Override
	protected BCiMemberNotificationEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return memberWeeklyNotificationEmailConfigurationTemplateITO;
	}

}
