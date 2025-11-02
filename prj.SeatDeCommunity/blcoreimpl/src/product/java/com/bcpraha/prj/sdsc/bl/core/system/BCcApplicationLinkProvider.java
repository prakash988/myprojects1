package com.bcpraha.prj.sdsc.bl.core.system;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;
import com.google.gson.Gson;

/**
 * <p>
 * Title: {@link BCcApplicationLinkProvider}
 * </p>
 * <p>
 * Description: Application link provider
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
 * @date 22. 12. 2016 14:17:45
 */
@Service
public class BCcApplicationLinkProvider implements BCiApplicationLinkProvider {

	private static final String SESSION_ID_PARAM = "SESSIONID";

	private static final String MODULE_PARAM = "MODULE";

	private static final String DEPARTMENT_PARAM = "DEPARTMENT";

	private static final String SLOT_MACHINE_ROUTE_PATH = "slotMachine";

	private static final String SLOT_MACHINE_CONFIGURATION_PATH = "slotMachineConfig";

	private static final String SPINNING_WHEEL_ROUTE_PATH = "spinningWheel";

	private static final String SPINNING_WHEEL_CONFIGURATION_PATH = "spinningWheelConfig";
	
	private static final String IMG_URL = "system/readImage.downmedia";

	private static final String IMG_ID_PARAM_NAME = "imageId";

	@Override
	public String getApplicationLink(BCnApplicationModule aApplicationModule, BCnDepartment aDepartment) {
		String url = resolveUrl(null, null, aApplicationModule, aDepartment, null, null);
		return url;
	}

	@Override
	public boolean isInternalLink(String aUrl) {

		if (StringUtils.isEmpty(aUrl)) {
			return false;
		}
		String applicationUrl = BCcApplicationLinkConfiguration.getApplicationUrl();

		String normalizedApplicationUrl = normalizeUrl(applicationUrl);
		String normalizedUrl = normalizeUrl(aUrl);

		if (StringUtils.startsWith(normalizedUrl, normalizedApplicationUrl)) {
			if (StringUtils.contains(normalizedUrl, "#" + SLOT_MACHINE_ROUTE_PATH)) {
				return false;
			}

			return true;
		}

		return false;
	}

	private String normalizeUrl(String aUrl) {
		String url = StringUtils.removeStart(StringUtils.removeStart(StringUtils.removeStart(aUrl, "https://"), "http://"), "www.");
		return url;
	}

	@Override
	public String createForumTopicArticleLink(
			BCcDataId aForumTopicId,
			BCcDataId aArticleId,
			BCnDepartment aDepartment) {
		Map<String, String> params = new HashMap<>();
		params.put("articleId", aArticleId.toString());
		params.put("forumTopicId", aForumTopicId.toString());

		String url = resolveUrl(null, null, BCnApplicationModule.COMMUNITY, aDepartment, BCnViewType.FORUM_TOPIC.getRouteName(), params);

		return url;
	}

	@Override
	public String createGalleryLink(BCcDataId aGalleryId, BCnDepartment aDepartment) {
		Map<String, String> params = new HashMap<>();
		params.put("galleryId", aGalleryId.toString());

		String url = resolveUrl(null, null, BCnApplicationModule.COMMUNITY, aDepartment, BCnViewType.GALLERY.getRouteName(), params);

		return url;
	}

	@Override
	public String createGalleryMediaLink(
			BCcDataId aGalleryId,
			BCcDataId aGalleryMediaId,
			BCnDepartment aDepartment) {
		Map<String, String> params = new HashMap<>();
		params.put("galleryId", aGalleryId.toString());
		params.put("galleryMediaId", aGalleryMediaId.toString());

		String url = resolveUrl(null, null, BCnApplicationModule.COMMUNITY, aDepartment, BCnViewType.GALLERY.getRouteName(), params);

		return url;
	}

	@Override
	public String createGalleryMediaArticleLink(
			BCcDataId aGalleryId,
			BCcDataId aGalleryMediaId,
			BCcDataId aArticleId,
			BCnDepartment aDepartment) {

		Map<String, String> params = new HashMap<>();
		params.put("galleryId", aGalleryId.toString());
		params.put("galleryMediaId", aGalleryMediaId.toString());
		params.put("articleId", aArticleId.toString());

		String url = resolveUrl(null, null, BCnApplicationModule.COMMUNITY, aDepartment, BCnViewType.GALLERY.getRouteName(), params);

		return url;
	}

	@Override
	public String createSlotMachineLink(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId,
			BCnDepartment aDepartment) {

		Map<String, String> params = new HashMap<>();
		if (aCompetitionId != null) {
			params.put("competitionId", aCompetitionId.toString());
		}
		if (aSalesmanId != null) {
			params.put("salesmanId", aSalesmanId.toString());
		}

		String url = resolveUrl(null, null, BCnApplicationModule.SALESMAN, aDepartment, SLOT_MACHINE_ROUTE_PATH, params);

		return url;
	}

	@Override
	public String createSlotMachineConfigurationLink(
			BCcDataId aCompetitionId, BCnDepartment aDepartment) {

		Map<String, String> params = new HashMap<>();
		if (aCompetitionId != null) {
			params.put("competitionId", aCompetitionId.toString());
		}

		String url = resolveUrl(null, null, BCnApplicationModule.SALESMAN, aDepartment, SLOT_MACHINE_CONFIGURATION_PATH, params);

		return url;

	}

	@Override
	public String createSpinningWheelLink(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId,
			BCnDepartment aDepartment) {

		Map<String, String> params = new HashMap<>();
		if (aCompetitionId != null) {
			params.put("competitionId", aCompetitionId.toString());
		}
		if (aSalesmanId != null) {
			params.put("salesmanId", aSalesmanId.toString());
		}

		String url = resolveUrl(null, null, BCnApplicationModule.SALESMAN, aDepartment, SPINNING_WHEEL_ROUTE_PATH, params);

		return url;
	}

	@Override
	public String createSpinningWheelConfigurationLink(
			BCcDataId aCompetitionId, BCnDepartment aDepartment) {

		Map<String, String> params = new HashMap<>();
		if (aCompetitionId != null) {
			params.put("competitionId", aCompetitionId.toString());
		}

		String url = resolveUrl(null, null, BCnApplicationModule.SALESMAN, aDepartment, SPINNING_WHEEL_CONFIGURATION_PATH, params);

		return url;

	}

	@Override
	public String createSalesmanPrizeLink(BCnDepartment aDepartment) {
		String url = resolveUrl(
				null,
				null,
				BCnApplicationModule.COMMUNITY,
				aDepartment,
				BCnViewType.SALESMAN_PRIZE.getRouteName(), null);

		return url;
	}

	@Override
	public Map<String, String> prepareSaleRegistrationListUlrParams(BCnSaleRegistrationFilterType aSaleRegistrationFilterType) {
		Map<String, String> urlParams = Map.of("saleRegistrationFilterType", aSaleRegistrationFilterType.toString());
		return urlParams;
	}

	@Override
	public String encodeImageSrc(BCcDataId aImageId, BCnImageType aImageType) {

		StringBuilder sb = new StringBuilder();
		sb.append(IMG_URL).append("?").append(IMG_ID_PARAM_NAME).append("=").append(aImageId);
		if (aImageType != null) {
			sb.append("&").append("imageType").append("=").append(aImageType);
		}

		return sb.toString();
	}

	@Override
	public BCcDataId decodeImageSrc(String aImageSrc) {
		String imageIdString = resolveImageIdString(aImageSrc);

		if (StringUtils.isEmpty(imageIdString) || !StringUtils.contains(
				imageIdString,
				BCcgMetadata.DRE_IMAGE_ENTITY.IMAGE_ID_ROOT_PRIMARY_KEY)) {
			return null;
		}

		BCcDataId imageId = new BCcDataId(imageIdString);
		return imageId;
	}

	private static String resolveImageIdString(String aSrc) {
		int i = aSrc.lastIndexOf("?");
		if (i > 0) {
			String url = aSrc.substring(0, i);
			if (StringUtils.equals(IMG_URL, url)) {
				String params = aSrc.substring(i + 1);

				for (String param : params.split("&")) {
					String[] pair = param.split("=");
					if (pair.length < 2) {
						continue;
					}

					if (StringUtils.equals(pair[0], IMG_ID_PARAM_NAME)) {
						return pair[1];
					}
				}
			}
		}

		return null;
	}

	private String resolveUrl(
			String aAdditionalParameters,
			String aSessionId,
			BCnApplicationModule aApplicationModule,
			BCnDepartment aDepartment,
			String aRoute,
			Map<String, String> aRouteParams) {

		String baseUrl = BCcApplicationLinkConfiguration.getApplicationUrl();

		if (StringUtils.isBlank(baseUrl)) {
			throw new IllegalArgumentException("Cant create valid link without base url! ");
		}
		StringBuilder sb = new StringBuilder();

		sb.append(baseUrl);

		boolean firstParam = true;
		if (!StringUtils.isBlank(aSessionId)) {
			sb.append("?" + SESSION_ID_PARAM + "=").append(aSessionId);
			firstParam = false;
		}

		if (aApplicationModule != null) {
			sb.append(firstParam ? "?" : "&");
			sb.append(MODULE_PARAM + "=").append(aApplicationModule.getName());
			firstParam = false;
		}
		if (aDepartment != null) {
			sb.append(firstParam ? "?" : "&");
			sb.append(DEPARTMENT_PARAM + "=").append(aDepartment.getName());
			firstParam = false;
		}

		if (!StringUtils.isBlank(aAdditionalParameters)) {
			sb.append(firstParam ? "?" : "&");
			sb.append(aAdditionalParameters);
		}

		if (!StringUtils.isBlank(aRoute)) {
			sb.append("#").append(aRoute).append("/");
		}

		if (aRouteParams != null && !aRouteParams.isEmpty()) {
			String jsonParams = new Gson().toJson(aRouteParams);
			String encodedParams = new String(Base64.getEncoder().encode(jsonParams.getBytes()));
			sb.append(encodedParams);
		}

		String url = sb.toString();
		return url;
	}
}
