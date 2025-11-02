package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnExternalProtocolCarModelType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbProtocolCarModel;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbProtocolCarModel;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbProtocolCarModelExportProvider}
 * </p>
 * <p>
 * Description: IFDB protocol car model export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.11.2020 13:50
 */
@Service
public class BCcExternalIfdbProtocolCarModelExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbProtocolCarModel, BCcExternalProtocolCarModelEO>
		implements BCiExternalIfdbProtocolCarModelExportProvider {

	private static final String CAR_MODEL_TYPE_CODE = "Car Family";
	private static final int MAX_DISCOUNT_COMMENT_LENGTH = 255;

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcDataId> externalProtocolCarModelIdList = protocolDAO.getExternalProtocolCarModelIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				BCnExternalProtocolCarModelType.PROTOCOL_CAR_MODEL,
				aIsExportRequired,
				aLastExportLogId);
		return externalProtocolCarModelIdList;
	}

	@Override
	protected BCcExternalProtocolCarModelEO loadExportedData(BCcDataId aDataId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcExternalProtocolCarModelEO externalProtocolCarModelEO = protocolDAO.getExternalProtocolCarModel(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalProtocolCarModelEO;
	}

	@Override
	protected BCiIfdbProtocolCarModel convertRecord(
			BCcExternalProtocolCarModelEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCcProtocolCarModelEO protocolCarModelEO = aDataEO.getProtocolCarModel();
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionCarModelEO.getProtocolBaseCondition().getProtocolType();
		BCcCurrencyEO currencyEO = protocolTypeEO.getMarketMandant().getMarket().getCurrency();
		BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();
		BCcProtocolEO protocolEO = protocolCarModelEO.getProtocol();

		String discountTypeCode = resolveDiscountTypeCode(protocolCarModelEO);

		BCcDataValidityPeriod period = resolveProtocolBasedDataValidityPeriod(
				protocolEO,
				protocolCarModelEO.getValidSince(),
				protocolCarModelEO.getValidUntil(),
				protocolCarModelEO.isDeleted());

		BCcIfdbProtocolCarModel ifdbProtocolCarModel = new BCcIfdbProtocolCarModel();
		ifdbProtocolCarModel.setProtocolCarModelCode(protocolCarModelEO.getProtocolCarModelCode());
		ifdbProtocolCarModel.setProtocolCode(protocolEO.getProtocolCode());
		ifdbProtocolCarModel.setCarModelTypeCode(CAR_MODEL_TYPE_CODE);
		ifdbProtocolCarModel.setCarModelCode(resolveCarModelCode(carModelEO));
		ifdbProtocolCarModel.setCarModelVersionCode(null);
		ifdbProtocolCarModel.setValidSince(period.getValidSince());
		ifdbProtocolCarModel.setValidUntil(period.getValidUntil());
		ifdbProtocolCarModel.setCurrencyCode(currencyEO.getExternalItemCodeOrDefault());
		ifdbProtocolCarModel.setDiscountTypeCode(discountTypeCode);
		ifdbProtocolCarModel.setDiscount(protocolCarModelEO.getDiscount());
		ifdbProtocolCarModel.setDiscountAmount(null);
		ifdbProtocolCarModel.setDiscountComment(resolveDiscountComment(protocolCarModelEO));
		ifdbProtocolCarModel.setDealerRestMargin(protocolCarModelEO.getDealerRestMargin());
		ifdbProtocolCarModel.setDealerRestMarginAmount(protocolCarModelEO.getDealerRestMarginAmount());

		return ifdbProtocolCarModel;
	}

	private String resolveDiscountTypeCode(BCcProtocolCarModelEO aProtocolCarModelEO) {
		BCnDiscountType discountType = aProtocolCarModelEO.getDiscountType();

		String discountTypeCode;
		if (BCnDiscountType.DISCOUNT_WITHOUT_OPTIONS.equals(discountType)) {
			discountTypeCode = "PriceListwithoutOption";
		}
		else if (BCnDiscountType.DISCOUNT_WITH_OPTIONS.equals(discountType)) {
			discountTypeCode = "PriceListwithOption ";
		}
		else {
			discountTypeCode = null;
		}

		return discountTypeCode;
	}

	private String resolveDiscountComment(BCcProtocolCarModelEO aProtocolCarModelEO) {
		String comment = Stream.of(
				aProtocolCarModelEO.getCarModelComment(),
				aProtocolCarModelEO.getPremiumComment()).filter(StringUtils::isNotEmpty).collect(
				Collectors.joining(" "));

		if (StringUtils.isNotEmpty(comment)) {
			if (comment.length() > MAX_DISCOUNT_COMMENT_LENGTH) {
				comment = StringUtils.substring(comment, 0, MAX_DISCOUNT_COMMENT_LENGTH);
			}
		}

		return comment;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalProtocolCarModelEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		aDataEO.setExportRequired(false);

		BCcExternalProtocolCarModelLogEO externalProtocolCarModelLogEO = new BCcExternalProtocolCarModelLogEO();
		externalProtocolCarModelLogEO.setExternalProtocolCarModel(aDataEO);
		externalProtocolCarModelLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalProtocolCarModelLogEO = protocolDAO.insertExternalProtocolCarModelLog(externalProtocolCarModelLogEO);
		aDataEO.setLastExternalExportLog(externalProtocolCarModelLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalProtocolCarModelEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getProtocolDAO().deleteExternalProtocolCarModelLog(e));

	}

	@Override
	public BCiCsvSerializer<BCiIfdbProtocolCarModel> resolveCsvSerializer() {
		return createCsvSerializer();
	}

	@Override
	protected Class<BCiIfdbProtocolCarModel> getExportDataClass() {
		return BCiIfdbProtocolCarModel.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.PROTOCOL_CAR_MODEL;
	}
}
