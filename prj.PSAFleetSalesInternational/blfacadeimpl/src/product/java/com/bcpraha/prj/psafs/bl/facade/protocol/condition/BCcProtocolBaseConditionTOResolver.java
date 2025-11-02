package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCcgdProtocolBaseConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCcgdProtocolBaseConditionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCiProtocolBaseConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCiProtocolBaseConditionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionTOResolver}
 * </p>
 * <p>
 * Description: protocol TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/6/2020 8:22 AM
 */
@Service
public class BCcProtocolBaseConditionTOResolver extends BCcCommonTOResolver implements BCiProtocolBaseConditionTOResolver {

	@Autowired
	private BCcProtocolBaseConditionTOHelper protocolBaseConditionTOHelper;

	@Override
	public BCiProtocolBaseConditionTemplateReportDataOTO resolveProtocolBaseConditionTemplateReportData(
			BCcDataId aCarModelSetId,
			BCcMandantEO aMandantEO,
			BCnProtocolBaseConditionTemplateType aTemplateType,
			List<BCcDataId> aProtocolTypeIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);
		List<BCiProtocolBaseConditionTemplateReportItemOTO> reportItemList = carModelSetEO.getCarModelSetItemCollection().stream()
				.map(e -> protocolBaseConditionTOHelper.fillProtocolBaseConditionTemplateReportItemOTO(
						new BCcgdProtocolBaseConditionTemplateReportItemOTO(),
						e.getCarModel()))
				.collect(Collectors.toList());

		List<String> protocolTypeNameList = aProtocolTypeIdList.stream()
				.distinct()
				.map(aProtocolType -> protocolDAO.getProtocolType(aProtocolType, LockMode.NONE))
				.map(BCcProtocolTypeEO::getProtocolTypeName)
				.sorted(Comparator.naturalOrder())
				.collect(Collectors.toList());

		BCiProtocolBaseConditionTemplateReportDataOTO protocolBaseConditionTemplateReportDataOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionTemplateReportDataOTO(
				new BCcgdProtocolBaseConditionTemplateReportDataOTO(),
				aMandantEO,
				aTemplateType,
				carModelSetEO,
				reportItemList,
				protocolTypeNameList, false);

		return protocolBaseConditionTemplateReportDataOTO;

	}

	@Override
	public BCiProtocolBaseConditionTemplateReportDataOTO resolveProtocolBaseConditionTemplateReportData(BCcDataId aProtocolBaseConditionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
				aProtocolBaseConditionId,
				LockMode.NONE);

		BCcCarModelSetEO carModelSetEO = protocolBaseConditionEO.getCarModelSet();
		if (carModelSetEO == null) {
			throw new IllegalStateException("CarModelSet is null!");
		}

		BCcMandantEO mandantEO = carModelSetEO.getMandant();
		BCnProtocolBaseConditionTemplateType protocolBaseConditionTemplateType = BCnProtocolBaseConditionTemplateType.CAR_MODEL_SET;

		List<BCiProtocolBaseConditionTemplateReportItemOTO> reportItemList = protocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream()
				.filter(e -> e.getProtocol() == null)
				.map(protocolBaseConditionCarModelEO -> protocolBaseConditionTOHelper.fillProtocolBaseConditionTemplateReportItemOTO(
						new BCcgdProtocolBaseConditionTemplateReportItemOTO(),
						protocolBaseConditionCarModelEO,
						true))
				.collect(Collectors.toList());

		List<String> protocolTypeNameList = Collections.singletonList(protocolBaseConditionEO.getProtocolType().getProtocolTypeName());

		BCiProtocolBaseConditionTemplateReportDataOTO protocolBaseConditionTemplateReportDataOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionTemplateReportDataOTO(
				new BCcgdProtocolBaseConditionTemplateReportDataOTO(),
				mandantEO,
				protocolBaseConditionTemplateType,
				carModelSetEO,
				reportItemList,
				protocolTypeNameList,
				true);

		return protocolBaseConditionTemplateReportDataOTO;
	}
}
