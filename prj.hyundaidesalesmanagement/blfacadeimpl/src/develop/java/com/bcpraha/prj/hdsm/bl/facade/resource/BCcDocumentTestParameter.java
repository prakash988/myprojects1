package com.bcpraha.prj.hdsm.bl.facade.resource;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;


/**
 * <p>Title: {@link BCcDocumentTestParameter}</p>
 * <p>Description: Document test parameter</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 6.2.2013 23:34:22
 * @version $Rev: 403 $
 *
 */
public class BCcDocumentTestParameter extends BCcCommonTestParameter implements BCiDocumentTestParameter {

	private final byte[] documentData;
	private final String documentName;


	/**
	 * Constructs {@link BCcDocumentTestParameter}
	 * @param aUser Test user
	 * @param aDocumentData Document data
	 * @param aDocumentName Document name
	 */
	public BCcDocumentTestParameter(BCiBenutzerTestParameter aUser, byte[] aDocumentData, String aDocumentName) {
		super(aUser);
		documentData = aDocumentData;
		documentName = aDocumentName;
	}

	@Override
	public byte[] getDocumentData() {
		return documentData;
	}

	@Override
	public String getDocumentName() {
		return documentName;
	}

}
