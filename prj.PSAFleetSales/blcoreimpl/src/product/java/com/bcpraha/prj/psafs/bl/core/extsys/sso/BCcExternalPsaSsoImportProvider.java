package com.bcpraha.prj.psafs.bl.core.extsys.sso;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.sso.user.BCiPsaSsoUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSsoUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalPsaSsoImportProvider}
 * </p>
 * <p>
 * Description: External PSA SSO import provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 12. 12. 2013 10:45:42
 */
@Service
public class BCcExternalPsaSsoImportProvider extends BCcExternalCommonImportProvider implements BCiExternalPsaSsoImportProvider {

	@Override
	public BCcDataId importData(BCnMandant aMandant, BCiPsaSsoUser aPsaSsoUser, StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);
		BCcDataId mandantId = mandantEO.getMandantId();

		// Find/update/insert external SSO user

		String ssoUserIdent = aPsaSsoUser.getId();
		BCcExternalSsoUserEO externalSsoUserEO = systemDAO.findExternalSsoUser(mandantId, ssoUserIdent);

		List<String> violationIdentification = Collections.singletonList("SSO user ident: [" + ssoUserIdent + "]");

		boolean isSsoUserValid;

		if (externalSsoUserEO == null) {

			externalSsoUserEO = new BCcExternalSsoUserEO();
			externalSsoUserEO.setMandant(mandantEO);
			externalSsoUserEO.setUserIdent(ssoUserIdent);

			fillExternalSsoUserEO(externalSsoUserEO, aPsaSsoUser);

			isSsoUserValid = validateInsert(externalSsoUserEO, violationIdentification, aViolationCollector);
			if (isSsoUserValid) {
				externalSsoUserEO = systemDAO.insertExternalSsoUser(externalSsoUserEO);
			}
		}
		else {
			fillExternalSsoUserEO(externalSsoUserEO, aPsaSsoUser);
			isSsoUserValid = validateUpdate(externalSsoUserEO, systemDAO, violationIdentification, aViolationCollector);
		}

		if (!isSsoUserValid) {
			// The import failed, no need to go on
			return null;
		}

		// Find/update/insert dealer person for valid external SSO user

		BCcDataId externalSsoUserId = externalSsoUserEO.getExternalSsoUserId();
		String rrdiNumber = externalSsoUserEO.getRrdiNumber();
		BCcDealerEO dealerEO = dealerDAO.findDealerByRrdiNumber(mandantId, rrdiNumber);

		if (dealerEO == null) {

			getLogger().error("No dealer with RRDI [" + rrdiNumber + "]! UserIdent: [" + externalSsoUserEO.getUserIdent() + "]");
			handleInvalidDealerPersonLinks(mandantId, externalSsoUserId, null);
		}
		else {

			BCcDataId dealerId = dealerEO.getDealerId();
			BCcDealerPersonEO dealerPersonEO = dealerDAO.findDealerPersonForExternalSsoUser(dealerId, externalSsoUserId);

			violationIdentification = Collections.singletonList("Dealer ID: [" + dealerId + "], SSO user ident: [" + ssoUserIdent + "]");

			boolean isDealerPersonValid;

			if (dealerPersonEO == null) {

				dealerPersonEO = new BCcDealerPersonEO();
				dealerPersonEO.setDealer(dealerEO);

				fillDealerPersonEO(dealerPersonEO, externalSsoUserEO);

				isDealerPersonValid = validateInsert(dealerPersonEO, violationIdentification, aViolationCollector);
				if (isDealerPersonValid) {
					dealerPersonEO = dealerDAO.insertDealerPerson(dealerPersonEO);
				}
			}
			else {
				fillDealerPersonEO(dealerPersonEO, externalSsoUserEO);
				validateUpdate(dealerPersonEO, dealerDAO, violationIdentification, aViolationCollector);
			}

//			 getLogger().debug(
//			 "SSO user import SUCCESS! ID: [" + externalSsoUserId + "], userIdent: [" +
//			 externalSsoUserEO.getUserIdent() + "]");

			handleInvalidDealerPersonLinks(mandantId, externalSsoUserId, dealerPersonEO.getDealerPersonId());
		}

		return externalSsoUserId;
	}

	@Override
	public void afterImport(
			BCnMandant aMandant,
			Set<BCcDataId> aImportedExternalSsoUserIdSet,
			Set<String> aPermanentSsoUserIdentSet,
			BCiProgressHolder aProgressHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		BCcDataId mandantId = systemDAO.getMandant(aMandant).getMandantId();
		List<BCcExternalSsoUserEO> externalSsoUserList = systemDAO.getExternalSsoUserList(mandantId);

		for (BCcExternalSsoUserEO externalSsoUserEO : externalSsoUserList) {

			aProgressHolder.update();

			BCcDataId externalSsoUserId = externalSsoUserEO.getExternalSsoUserId();

			if (aImportedExternalSsoUserIdSet.contains(externalSsoUserId) || aPermanentSsoUserIdentSet.contains(externalSsoUserEO.getUserIdent())) {
				continue;
			}

			externalSsoUserEO.setActive(false);
			getLogger().debug("SSO user with id [" + externalSsoUserId + "] has been deactivated!");

			String rrdiNumber = externalSsoUserEO.getRrdiNumber();
			BCcDealerEO dealerEO = dealerDAO.findDealerByRrdiNumber(mandantId, rrdiNumber);

			if (dealerEO == null) {
				getLogger().error("No dealer with RRDI [" + rrdiNumber + "]! UserIdent: [" + externalSsoUserEO.getUserIdent() + "]");
				continue;
			}

			BCcDataId dealerId = dealerEO.getDealerId();
			BCcDealerPersonEO dealerPersonEO = dealerDAO.findDealerPersonForExternalSsoUser(dealerId, externalSsoUserId);

			if (dealerPersonEO != null) {
				handleDeactivation(dealerPersonEO);
			}
		}

		// Deactivate/delete dealer persons with no SSO user linked to them
		List<BCcDealerEO> dealerList = dealerDAO.resolveDealerList(mandantId, null, null, null, null, null, null, null, null);
		for (BCcDealerEO dealerEO : dealerList) {
			List<BCcDealerPersonEO> dealerPersonList = dealerDAO.resolveDealerPersonList(dealerEO.getDealerId(), null, null, false);
			for (BCcDealerPersonEO dealerPersonEO : dealerPersonList) {
				aProgressHolder.update();
				handleDeactivation(dealerPersonEO);
			}
		}
	}

	private void fillExternalSsoUserEO(BCcExternalSsoUserEO aExternalSsoUserEO, BCiPsaSsoUser aPsaSsoUser) {

		String firstName = normalize(aPsaSsoUser.getVorname());
		String lastName = normalize(aPsaSsoUser.getName());

		aExternalSsoUserEO.setActive(true);
		aExternalSsoUserEO.setFirstName(firstName);
		aExternalSsoUserEO.setLastName(lastName);
		aExternalSsoUserEO.setRrdiNumber(aPsaSsoUser.getRrdi());

		BCcUserEO userEO = aExternalSsoUserEO.getUser();
		if (userEO != null) {
			userEO.setFirstName(firstName);
			userEO.setLastName(lastName);
		}
	}

	private String normalize(String aS) {
		StringBuilder sb = new StringBuilder();
		normalize(sb, aS, 0, " ", "-");
		return sb.toString();
	}

	private void normalize(StringBuilder aSb, String aS, int aI, String... aDelims) {

		if (aDelims == null) {
			return;
		}

		if (aDelims.length == aI) {
			String s = aS.toLowerCase();
			aSb.append(s.substring(0, 1).toUpperCase()).append(s.substring(1));
			return;
		}

		boolean fst = true;
		for (String string : aS.split(aDelims[aI])) {
			if (!fst) {
				aSb.append(aDelims[aI]);
			}
			fst = false;
			normalize(aSb, string, aI + 1, aDelims);
		}
	}

	private void fillDealerPersonEO(BCcDealerPersonEO aDealerPersonEO, BCcExternalSsoUserEO aExternalSsoUser) {

		aDealerPersonEO.setActive(true);
		aDealerPersonEO.setFirstName(aExternalSsoUser.getFirstName());
		aDealerPersonEO.setLastName(aExternalSsoUser.getLastName());
		aDealerPersonEO.setExternalSsoUser(aExternalSsoUser);
	}

	private void handleInvalidDealerPersonLinks(BCcDataId aMandantId, BCcDataId aExternalSsoUserId, BCcDataId aNewLinkedDealerPersonId) {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
		List<BCcDealerPersonEO> dealerPersonEOList = dealerDAO.resolveDealerPersonForExternalSsoUserList(aMandantId, aExternalSsoUserId);

		for (BCcDealerPersonEO dealerPersonEO : dealerPersonEOList) {

			BCcDataId dealerPersonId = dealerPersonEO.getDealerPersonId();
			if (dealerPersonId.equals(aNewLinkedDealerPersonId)) {
				continue;
			}

			if (aNewLinkedDealerPersonId != null) {
				getLogger().warn(
						"Found multiple dealer persons referencing the same SSO user! Dealer person ID: [" + dealerPersonId + "], SSO user ID: ["
								+ aExternalSsoUserId + "]");
			}

			dealerPersonEO.setExternalSsoUser(null);
			handleDeactivation(dealerPersonEO);
		}
	}

	private void handleDeactivation(BCcDealerPersonEO aDealerPersonEO) {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
		BCcDataId dealerPersonId = aDealerPersonEO.getDealerPersonId();
		boolean isDealerPersonReferenced = dealerDAO.resolveIsDealerPersonReferenced(dealerPersonId);

		if (isDealerPersonReferenced) {
			aDealerPersonEO.setActive(false);
			getLogger().debug("Dealer person with id [" + dealerPersonId + "] has been deactivated!");
		}
		else {
			dealerDAO.deleteDealerPerson(aDealerPersonEO);
			getLogger().debug("Dealer person with id [" + dealerPersonId + "] has been deleted (no references to this person found)!");
		}
	}

}
