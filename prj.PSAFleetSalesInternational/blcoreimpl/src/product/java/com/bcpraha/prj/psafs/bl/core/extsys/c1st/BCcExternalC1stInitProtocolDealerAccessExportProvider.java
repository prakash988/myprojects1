package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCcC1stProtocolDealerAccess;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stProtocolDealerAccess;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stInitProtocolDealerAccessExportProvider}
 * </p>
 * <p>
 * Description: external C1st init protocol dealer access export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.10.2022 7:49
 */
@Service
public class BCcExternalC1stInitProtocolDealerAccessExportProvider
		extends BCcExternalC1stInitCommonExportProvider<BCiC1stProtocolDealerAccess, BCcProtocolDealerAccessEO> {

	@Override
	protected BCiC1stProtocolDealerAccess convertRecord(BCcProtocolDealerAccessEO aProtocolDealerAccessEO) {

		BCcProtocolEO protocolEO = aProtocolDealerAccessEO.getProtocol();

		BCcC1stProtocolDealerAccess c1stProtocolDealerAccess = new BCcC1stProtocolDealerAccess();
		c1stProtocolDealerAccess.setProtocolCode(protocolEO.getProtocolCode());
		c1stProtocolDealerAccess.setDealerNumber(aProtocolDealerAccessEO.getDealer().getDealerNumber());
		c1stProtocolDealerAccess.setValidSince(
				aProtocolDealerAccessEO.getEffectiveValidSince());
		c1stProtocolDealerAccess.setValidUntil(aProtocolDealerAccessEO.getEffectiveValidUntil());

		return c1stProtocolDealerAccess;
	}

	@Override
	public String resolveExportName() {
		return "Dealer Relation";
	}

	@Override
	protected Class<BCiC1stProtocolDealerAccess> getExportDataClass() {
		return BCiC1stProtocolDealerAccess.class;
	}
}
