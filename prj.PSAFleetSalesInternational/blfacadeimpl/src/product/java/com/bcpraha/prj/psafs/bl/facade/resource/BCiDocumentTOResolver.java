package com.bcpraha.prj.psafs.bl.facade.resource;

import java.util.Collection;
import java.util.List;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemITO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiDataDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCiDocumentTOResolver}
 * </p>
 * <p>
 * Description: Document TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 19.3.2013 22:05:41
 */
public interface BCiDocumentTOResolver {

	/**
	 * Gets document
	 *
	 * @param aDocumentId Identifier of the document
	 * @return document
	 */
	BCiDocumentOTO getDocument(BCcDataId aDocumentId);

	/**
	 * Uploads new document
	 *
	 * @param aNewDocumentITO Document data
	 * @return Identifier of the uploaded document
	 */
	BCcDataId uploadDocument(BCiDocumentITO aNewDocumentITO);

	/**
	 * Updates document
	 *
	 * @param aDocumentId Identifier of the document
	 * @param aDocumentITO Document data
	 */
	void updateDocument(BCcDataId aDocumentId, BCiDocumentITO aDocumentITO);

	/**
	 * Updates the documents of the particular "Data"
	 *
	 * @param <DataEO> The type of the "Data"
	 * @param <DataDocumentEO> The type of the "Data Document"
	 * @param aDataEO Data
	 * @param aDataDocumentList List of data documents
	 * @param aUpdateDataDocumentCommand The command for document updates
	 * @param aUpdateDataDocumentCollection Indicates whether the data document collections will be
	 * 		updated or not
	 */
	<DataEO extends BCcCommonPersistentEO, DataDocumentEO extends BCiDataDocumentEO> void updateDataDocuments(
			DataEO aDataEO,
			List<BCiDataDocumentItemITO> aDataDocumentList,
			BCiUpdateDataDocumentCommand<DataEO, DataDocumentEO> aUpdateDataDocumentCommand,
			boolean aUpdateDataDocumentCollection);

	interface BCiUpdateDataDocumentCommand<DataEO extends BCcCommonPersistentEO, DataDocumentEO extends BCiDataDocumentEO> {

		/**
		 * Gets data document collection
		 *
		 * @param aDataEO Data EO
		 * @return collection of the data documents
		 */
		Collection<DataDocumentEO> getDataDocumentCollection(DataEO aDataEO);

		/**
		 * Creates new instance of the data document EO
		 *
		 * @param aDataEO The data EO
		 * @return the data document EO
		 */
		DataDocumentEO createDataDocumentEO(DataEO aDataEO);

		/**
		 * Fills the data document EO
		 *
		 * @param aDataDocumentEO The data document EO
		 * @param aDocumentEO The document EO
		 * @param aDataDocumentItemITO Source data
		 * @param aSortOrder Current sort order
		 */
		void fillDataDocumentEO(
				DataDocumentEO aDataDocumentEO,
				BCcDocumentEO aDocumentEO,
				BCiDataDocumentItemITO aDataDocumentItemITO,
				Integer aSortOrder);

		/**
		 * Inserts data document EO
		 *
		 * @param aDataDocumentEO The data document EO
		 * @return reloaded data document EO
		 */
		DataDocumentEO insertDataDocumentEO(DataDocumentEO aDataDocumentEO);

		/**
		 * Deletes the data document EO
		 *
		 * @param aDataDocumentEO the data document EO
		 */
		void deleteDataDocumentEO(DataDocumentEO aDataDocumentEO);

	}

}
