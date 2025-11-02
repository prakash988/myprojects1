package com.bcpraha.prj.sdsc.bl.facade.resource;

import java.io.InputStream;
import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;

/**
 * <p>
 * Title: {@link BCtcImageFacadeTest}
 * </p>
 * <p>
 * Description: Image facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2149 $
 * @date 19.10.2016 22:14:04
 */
public class BCtcImageFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiImageFacade imageFacade;

	private final BCiImageTestParameter imageTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 * @throws Exception ...
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() throws Exception {

		InputStream imageBigInputStream = BCsStreamUtils.loadStream(null, "exampleImageBig.jpg", true);
		byte[] imageBigData = BCsStreamUtils.streamToByteArray(imageBigInputStream);

		InputStream imageSmallInputStream = BCsStreamUtils.loadStream(null, "exampleImageSmall.jpg", true);
		byte[] imageSmallData = BCsStreamUtils.streamToByteArray(imageSmallInputStream);

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcImageTestParameter(BCsTestUserHelper.ADMINISTRATOR_BROWN_NC, imageBigData));

		// [1]
		parameterBag.add(new BCcImageTestParameter(BCsTestUserHelper.ADMINISTRATOR_BROWN_NC, imageSmallData));

		// [2]
		parameterBag.add(new BCcImageTestParameter(BCsTestUserHelper.SERVICE_MANAGER_HASLER, imageSmallData));

		// [3]
		parameterBag.add(new BCcImageTestParameter(BCsTestUserHelper.SERVICE_ADVISOR_LUWAK, imageBigData));

		// [4]
		parameterBag.add(new BCcImageTestParameter(BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL, imageSmallData));

		// [5]
		parameterBag.add(new BCcImageTestParameter(BCsTestUserHelper.ADMINISTRATOR_BROWN_AS, imageBigData));

		// [6]
		parameterBag.add(new BCcImageTestParameter(BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES, imageBigData));

		// [7]
		parameterBag.add(new BCcImageTestParameter(BCsTestUserHelper.SPARE_PARTS_HASTIE, imageBigData));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcImageFacadeTest}
	 *
	 * @param aImageTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcImageFacadeTest(BCiImageTestParameter aImageTestParameter) {
		super();
		imageTestParameter = aImageTestParameter;
	}

	/**
	 * Tests {@link BCiImageFacade#uploadImage(com.bcpraha.common.common.BCiDocumentITO, com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO)}
	 * Tests {@link BCiImageFacade#getImage(BCcDataId, com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType)}
	 */
	@Test
	public void testUploadAndGetImage() {

		BCigdDocumentITO newDocumentITO = new BCcgdDocumentITO();
		newDocumentITO.setDocumentName("test");
		newDocumentITO.setDocumentExtension("dat");
		newDocumentITO.setDocumentData(imageTestParameter.getImageData());
		newDocumentITO.setCreateDate(BCsDateTimeUtils.createCurrentDate());
		newDocumentITO.setTemporary(false);

		BCcDataId imageId = imageFacade.uploadImage(newDocumentITO, null);

		for (BCnImageType imageType : BCnImageType.values()) {
			BCiDocumentOTO imageOTO = imageFacade.getImage(imageId, imageType);
			Assert.assertNotNull(imageOTO);

//			FileOutputStream fileOutputStream = new FileOutputStream("C:/Temp/image" + imageType + ".jpg");
//			fileOutputStream.write(imageOTO.getDocumentData());
//			fileOutputStream.flush();
//			fileOutputStream.close();
		}
	}

	/**
	 * Tests {@link BCiImageFacade#uploadImage(com.bcpraha.common.common.BCiDocumentITO, com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO)}
	 * Tests {@link BCiImageFacade#getImage(BCcDataId, com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType)}
	 */
	@Test
	public void testUploadAndGetMemberImage() {

		BCigdDocumentITO newDocumentITO = new BCcgdDocumentITO();
		newDocumentITO.setDocumentName("test");
		newDocumentITO.setDocumentExtension("dat");
		newDocumentITO.setDocumentData(imageTestParameter.getImageData());
		newDocumentITO.setCreateDate(BCsDateTimeUtils.createCurrentDate());
		newDocumentITO.setTemporary(false);

		BCcDataId imageId = imageFacade.uploadImage(newDocumentITO, null);

		for (BCnImageType imageType : BCnImageType.values()) {
			BCiDocumentOTO imageOTO = imageFacade.getImage(imageId, imageType);
			Assert.assertNotNull(imageOTO);

//			FileOutputStream fileOutputStream = new FileOutputStream("C:/Temp/image" + imageType + ".jpg");
//			fileOutputStream.write(imageOTO.getDocumentData());
//			fileOutputStream.flush();
//			fileOutputStream.close();
		}
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return imageTestParameter;
	}

}
