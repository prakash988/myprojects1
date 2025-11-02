package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiDataDokumentItemOTO}</p>
 * <p>Description: Data document item OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 2.5.2013 11:08:08
 * @version $Rev: 4406 $
 *
 */
@PlTO(idProperty = "dataIdDokument")
public interface BCiDataDokumentItemOTO extends BCiDataDokumentItemTO, BCiOutputDataObject {

	/* HPTASK simon.kohout 20.11.2017 8:32 ok?  */
	/**
	 * @return document descriptor
	 */
	//@Nullable(value = false)
	BCiKeyValueOTO<Long, String> getDokument();
	
}
