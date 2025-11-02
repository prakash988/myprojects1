package com.bcpraha.prj.psafs.bl.core.extsys.opv;

import java.util.Set;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCcgdOpvRequestValidationResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiOpvRequestValidationResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCigdOpvRequestValidationResultOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalOpvProvider}
 * </p>
 * <p>
 * Description: External OPV provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 20. 1. 2016 14:13:43
 */
@Service
public class BCcExternalOpvProvider extends BCcExternalCommonProvider implements BCiExternalOpvProvider {

	@Override
	protected String getExternalSystemCode(BCnMandant aMandant) {

		switch (aMandant) {
		case PEUGEOT:
			return "OPVAP";
		case CITROEN:
			return "OPVAC";
		case DS:
			return "OPVAD";
		default:
			throw new IllegalArgumentException("Unknown mandant [" + aMandant + "]!");
		}
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		throw new UnsupportedOperationException("Method getSupportedDataExportTypes not yet implemented.");
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method importExternalData not yet implemented.");
	}

	@Override
	public BCiDocumentOTO exportInternalData(
			BCiSessionUser aSessionUser,
			BCnExternalSystemDataExportType aDataExportType,
			BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method exportInternalData not yet implemented.");
	}

	@Override
	public BCiOpvRequestValidationResultOTO validateOpvRequest(BCnMandant aMandant, String aDealerNumber) {

		Set<String> dealerSetForRedirection;
		String redirectUrl;
		Set<String> redirectedDealerSet;

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			dealerSetForRedirection = BCcExternalOpvConfiguration.getPeugeotDealerSetForRedirection();
			redirectUrl = BCcExternalOpvConfiguration.getPeugeotRedirectUrl();
			redirectedDealerSet = BCcExternalOpvConfiguration.getPeugeotRedirectedDealerSet();
		}
		else if (BCnMandant.CITROEN.equals(aMandant)) {
			dealerSetForRedirection = BCcExternalOpvConfiguration.getCitroenDealerSetForRedirection();
			redirectUrl = BCcExternalOpvConfiguration.getCitroenRedirectUrl();
			redirectedDealerSet = BCcExternalOpvConfiguration.getCitroenRedirectedDealerSet();
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			dealerSetForRedirection = BCcExternalOpvConfiguration.getDsDealerSetForRedirection();
			redirectUrl = BCcExternalOpvConfiguration.getDsRedirectUrl();
			redirectedDealerSet = BCcExternalOpvConfiguration.getDsRedirectedDealerSet();
		}
		else {
			throw new IllegalArgumentException("Unknown mandant [" + aMandant + "]!");
		}

		if (!dealerSetForRedirection.contains(aDealerNumber)) {
			redirectUrl = null;
		}

		boolean postRequired = !redirectedDealerSet.contains(aDealerNumber);

		BCigdOpvRequestValidationResultOTO validationResultOTO = new BCcgdOpvRequestValidationResultOTO();
		validationResultOTO.setPostRequired(postRequired);
		validationResultOTO.setRedirectUrl(redirectUrl);

		return validationResultOTO;
	}

}
