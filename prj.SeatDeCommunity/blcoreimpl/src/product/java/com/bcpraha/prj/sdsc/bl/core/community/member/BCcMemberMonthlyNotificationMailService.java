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
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberMonthlyNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberNotificationMailDataOTO;

/**
 * <p>
 * Title: {@link BCcMemberMonthlyNotificationMailService}
 * </p>
 * <p>
 * Description: Member monthly notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20. 12. 2016 10:07:52
 * @version $Rev$
 */
@Service
public class BCcMemberMonthlyNotificationMailService extends BCcMemberNotificationMailService implements BCiMemberMonthlyNotificationMailService {

	@Autowired
	private BCiMemberMonthlyNotificationEmailConfigurationTemplateITO memberMonthlyNotificationEmailConfigurationTemplateITO;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiMemberNotificationMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiMemberNotificationMailDataOTO aData) {
		validateDateTimeInterval(aData);

		Map<String, Object> bodyParameters = super.initializeBodyParameters(aData);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		calendar.setTime(aData.getStartDate());
		String month = calendar.getDisplayName(Calendar.MONTH, Calendar.LONG, LocaleContextHolder.getLocale());

		bodyParameters.put("MONTH", month);
		bodyParameters.put("USER_NAME", aData.getUserName());

		String body = super.resolveHtmlTemplateBody(
				memberMonthlyNotificationEmailConfigurationTemplateITO.getHtmlTemplatePath(),
				bodyParameters);

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("MONTH", month);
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

		Date expectedStartDate = BCsDateTimeUtils.getStartOfMonth(calendar);
		Date expectedEndDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		if (!BCsObjectUtils.objectsEqual(expectedStartDate, startDate) || !BCsObjectUtils.objectsEqual(expectedEndDate, endDate)) {
			throw new BCxInvalidDataException("Invalid date time interval.");
		}

	}

	@Override
	protected BCiMemberNotificationEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return memberMonthlyNotificationEmailConfigurationTemplateITO;
	}

}
