package com.bcpraha.prj.psafs.bl.common.to.dealer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCiDataDocumentItemOTO;

/**
 * <p>
 * Title: {@link BCiDealerDocumentItemOTO}
 * </p>
 * <p>
 * Description: CUstomer document item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Jun 2, 2014 3:18:46 PM
 */
@PlTO(idProperty = "dataDocumentId")
@BlTO
public interface BCiDealerDocumentItemOTO extends BCiDataDocumentItemOTO, BCiOutputDataObject {
}
