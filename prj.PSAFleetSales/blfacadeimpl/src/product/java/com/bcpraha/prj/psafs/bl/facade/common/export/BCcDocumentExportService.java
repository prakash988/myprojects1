package com.bcpraha.prj.psafs.bl.facade.common.export;

import java.io.Serializable;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;

/**
 * <p>
 * Title: {@link BCcDocumentExportService}
 * </p>
 * <p>
 * Description: Document export service implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 13. 2. 2014 15:35:44
 * @version $Rev$
 */
@Service
public class BCcDocumentExportService implements BCiDocumentExportService {

	@Override
	public BCiDocumentOTO generateDataExport(
			BCiExportDataFilterITO<?> aDataFilter,
			BCcProcessTask<? extends Serializable> aProcessTask,
			BCiExportDataCommand<BCiExportDataFilterITO<?>> aDataCommand) {

		aProcessTask.setMessage(BCsLocalizator.getText(BCrBCBundle.COMMON_PROGRESSBAR_DATALOADING_TEXT));

		List<? extends BCiOutputDataObject> dataList = aDataCommand.getData(aDataFilter);
		if (dataList.size() != 1 || !(dataList.get(0) instanceof BCiDocumentOTO)) {
			throw new BCxInvalidDataException("Unexpected data entry count / format!");
		}

		aProcessTask.setMessage(BCsLocalizator.getText(BCrBCBundle.COMMON_PROGRESSBAR_REPORTGENERATING_TEXT));

		return (BCiDocumentOTO) dataList.get(0);
	}
}
