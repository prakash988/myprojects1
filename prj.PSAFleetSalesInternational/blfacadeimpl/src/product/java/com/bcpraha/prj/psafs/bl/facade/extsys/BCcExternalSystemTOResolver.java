package com.bcpraha.prj.psafs.bl.facade.extsys;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdExternalSystemDataExportInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdExternalSystemDataExportStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdExternalSystemDataExportStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnExternalSystemExportType;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalSystemTOResolver}
 * </p>
 * <p>
 * Description: External System TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 23.06.2022 11:55
 */
@Service
public class BCcExternalSystemTOResolver extends BCcCommonTOResolver implements BCiExternalSystemTOResolver {

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCcExternalSystemTOHelper externalSystemTOHelper;

	@Override
	public BCiExternalSystemDataExportStatisticsOTO resolveExternalSystemDataExportStatistics(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO) {

		List<BCiExternalSystemDataExportStatisticsItemOTO> statisticsItemList = Stream.of(BCnExternalSystemExportType.values()).map(
				aExternalSystemExportType -> {

					List<BCiExternalSystemDataExportInfoOTO> infoList = new ArrayList<>();
					aCustomerEO.getMarket().getMarketMandantCollection().forEach(aMarketMandantEO -> appendExternalSystemCustomerDataExportInfoOTO(
							aCustomerEO,
							aMarketMandantEO,
							aExternalSystemExportType.getExternalSystemType(),
							infoList));

					return externalSystemTOHelper.fillExternalSystemDataExportStatisticsItemOTO(
							new BCcgdExternalSystemDataExportStatisticsItemOTO(),
							infoList,
							aExternalSystemExportType);

				}).collect(Collectors.toList());

		BCnPermissionLevel externalSystemDataExportSchedulingPermissionLevel =
				customerSecurityResolver.resolveExternalSystemCustomerDataExportSchedulingPermissionLevel(
						aSessionUser,
						aCustomerEO.getCustomerId());

		BCiExternalSystemDataExportStatisticsOTO externalSystemDataExportStatisticsOTO =
				externalSystemTOHelper.fillExternalSystemDataExportStatisticsOTO(
						new BCcgdExternalSystemDataExportStatisticsOTO(),
						statisticsItemList,
						externalSystemDataExportSchedulingPermissionLevel);

		return externalSystemDataExportStatisticsOTO;
	}

	private void appendExternalSystemCustomerDataExportInfoOTO(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCnExternalSystemType aExternalSystemType,
			List<BCiExternalSystemDataExportInfoOTO> aExternalSystemDataExportInfoList) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcExternalCustomerEO externalCustomerEO = customerDAO.findExternalCustomer(
				aCustomerEO.getCustomerId(),
				aMarketMandantEO.getMarketMandantId(),
				aExternalSystemType.getItemCode());

		appendExternalSystemDataExportInfoOTO(aMarketMandantEO, aExternalSystemType, externalCustomerEO, aExternalSystemDataExportInfoList);
	}

	@Override
	public BCiExternalSystemDataExportStatisticsOTO resolveExternalSystemDataExportStatistics(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO) {

		List<BCiExternalSystemDataExportStatisticsItemOTO> statisticsItemList = Stream.of(BCnExternalSystemExportType.values()).map(e -> {

			List<BCiExternalSystemDataExportInfoOTO> infoList = new ArrayList<>();
			appendExternalSystemProtocolDataExportInfoOTO(aProtocolEO, e.getExternalSystemType(), infoList);

			return externalSystemTOHelper.fillExternalSystemDataExportStatisticsItemOTO(
					new BCcgdExternalSystemDataExportStatisticsItemOTO(),
					infoList,
					e);

		}).collect(Collectors.toList());

		BCnPermissionLevel externalSystemDataExportSchedulingPermissionLevel =
				protocolSecurityResolver.resolveExternalSystemProtocolDataExportSchedulingPermissionLevel(
						aSessionUser,
						aProtocolEO.getProtocolId());

		BCiExternalSystemDataExportStatisticsOTO externalSystemDataExportStatisticsOTO =
				externalSystemTOHelper.fillExternalSystemDataExportStatisticsOTO(
						new BCcgdExternalSystemDataExportStatisticsOTO(),
						statisticsItemList,
						externalSystemDataExportSchedulingPermissionLevel);

		return externalSystemDataExportStatisticsOTO;
	}

	private void appendExternalSystemProtocolDataExportInfoOTO(
			BCcProtocolEO aProtocolEO,
			BCnExternalSystemType aExternalSystemType,
			List<BCiExternalSystemDataExportInfoOTO> aExternalSystemDataExportInfoList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcMarketMandantEO marketMandantEO = aProtocolEO.getMarketMandant();
		BCcExternalProtocolEO externalProtocolEO = protocolDAO.findExternalProtocol(
				aProtocolEO.getProtocolId(),
				marketMandantEO.getMarketMandantId(),
				aExternalSystemType.getItemCode());

		appendExternalSystemDataExportInfoOTO(marketMandantEO, aExternalSystemType, externalProtocolEO, aExternalSystemDataExportInfoList);
	}

	private <U extends BCiExternalSystemDataLogEO> void appendExternalSystemDataExportInfoOTO(
			BCcMarketMandantEO aMarketMandantEO,
			BCnExternalSystemType aExternalSystemType,
			BCiExternalSystemExportableDataEO<U> aExternalSystemExportableDataEO,
			List<BCiExternalSystemDataExportInfoOTO> aExternalSystemDataExportInfoList) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		if (aExternalSystemExportableDataEO == null) {
			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(aExternalSystemType.getItemCode());

			BCcExternalSystemConfigurationEO externalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
					externalSystemEO.getExternalSystemId(),
					aMarketMandantEO.getMarketMandantId());
			if (externalSystemConfigurationEO == null || !externalSystemConfigurationEO.isExportSupported()) {
				return;
			}
		}

		BCiExternalSystemDataExportInfoOTO externalSystemDataExportInfoOTO = externalSystemTOHelper.fillExternalSystemDataExportInfoOTO(
				new BCcgdExternalSystemDataExportInfoOTO(),
				aMarketMandantEO.getMandant(),
				aExternalSystemExportableDataEO);
		aExternalSystemDataExportInfoList.add(externalSystemDataExportInfoOTO);
	}
}
