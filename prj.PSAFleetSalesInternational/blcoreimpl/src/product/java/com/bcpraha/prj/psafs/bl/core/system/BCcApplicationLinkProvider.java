package com.bcpraha.prj.psafs.bl.core.system;

import java.util.Base64;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCnViewType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcApplicationLinkProvider}
 * </p>
 * <p>
 * Description: Application link provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.09.2022 12:37
 */
@Service
public class BCcApplicationLinkProvider implements BCiApplicationLinkProvider {

	/* HPTASK simon.kohout 09.09.2022 12:47 BCcHomeJstlController */
	private static final String PARAM_TABS = "TABS";
	private static final String TAB_SEPARATOR = "|";
	private static final String PARAM_SEPARATOR = "-";

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	public String getFinancialApprovalUrl(BCcDataId aFinancialApprovalId, boolean aMobileApplication) {
		String url = resolveUrl(aMobileApplication, encodeViewData(BCnViewType.FINANCIAL_APPROVAL_DETAIL, aFinancialApprovalId, null));
		return url;
	}

	@Override
	public String getCustomerPaymentTermApprovalUrl(BCcDataId aCustomerPaymentTermApprovalId, boolean aMobileApplication) {
		String url = resolveUrl(aMobileApplication, encodeViewData(BCnViewType.CUSTOMER_PAYMENT_TERM_APPROVAL_DETAIL, aCustomerPaymentTermApprovalId, null));
		return url;
	}

	@Override
	public String getCustomerUrl(BCcDataId aCustomerId, boolean aMobileApplication) {
		String url = resolveUrl(aMobileApplication, encodeViewData(BCnViewType.CUSTOMER_DETAIL, aCustomerId, null));
		return url;
	}

	private String encodeViewData(BCnViewType aViewType, BCcDataId aDataId, Map<String, String> aRouteParams) {
		StringBuilder sb = new StringBuilder();

		sb.append(aViewType.getRouteCode());
		if (aDataId != null && aRouteParams != null) {
			throw new IllegalArgumentException();
		}

		if (aDataId != null) {
			sb.append(PARAM_SEPARATOR);
			sb.append(aDataId);
		}
		else if (aRouteParams != null) {
			sb.append(PARAM_SEPARATOR);
			boolean firstParam = true;
			Set<Map.Entry<String, String>> entries = aRouteParams.entrySet();
			for (Map.Entry<String, String> entry : entries) {
				if (firstParam) {
					sb.append(",");
				}
				sb.append(entry.getKey()).append("=").append(entry.getValue());
				firstParam = false;
			}

		}

		return sb.toString();
	}

	private String resolveUrl(boolean aMobileApplication, String... aTabData) {

		String baseUrl = BCcApplicationLinkConfiguration.getApplicationUrl();
		if (StringUtils.isBlank(baseUrl)) {
			throw new IllegalArgumentException("Cant create valid link without base url! ");
		}
		StringBuilder sb = new StringBuilder();

		sb.append(baseUrl);
		if (aMobileApplication) {
			sb.append(BCsCommonConsts.MOBILE_HOME_VIEW_REQUEST_MAPPING);
		}

		if (aTabData == null || aTabData.length < 1) {
			return sb.toString();
		}

		sb.append("?" + PARAM_TABS + "=");

		StringBuilder tabSb = new StringBuilder();
		boolean firstParam = true;
		for (String tabData : aTabData) {
			if (!firstParam) {
				tabSb.append(TAB_SEPARATOR);
			}
			tabSb.append(tabData);
			firstParam = false;
		}

		boolean encodingEnabled = BCcApplicationLinkConfiguration.isApplicationLinkEncodingEnabled();
		if (encodingEnabled) {
			sb.append(new String(Base64.getEncoder().encode(tabSb.toString().getBytes())));
		}
		else {
			sb.append(tabSb);
		}

		String url = sb.toString();
		return url;
	}

}
