/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 12.04.2019
 */
Ext.define('SDSC.component.batchImageUploadField.GalleryImageBox', {
	extend: 'Ext.Container',
	alias: 'widget.sdscGalleryImageBox',

	requires: [
		'BC.utils.MessageUtils',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	config: {
		/**
		 * @cfg {String} memberImageId
		 */
		imageId: undefined,

		/**
		 * @cfg {Number} imageSize
		 */
		imageSize: 66,

		/**
		 * @cfg {String} imageType {@link SDSC.EnumMetadata.resource.ImageType.constants}
		 */
		imageType: SDSC.EnumMetadata.resource.ImageType.constants.ORIGINAL.name,

		/**
		 * @cfg {File} imageFile
		 */
		imageFile: undefined,

		/**
		 * @cfg {Object} allowedImageTypes
		 */
		allowedImageTypes: { jpeg: 1, jpg: 1, png: 1, gif: 1, ico: 1 },

		/**
		 * @cfg {Object} cropData crop data to use for image cropping (x, y, width, height)
		 */
		cropData: undefined
	},

	layout: {
		type: 'vbox',
		// align: 'stretch'
	},

	items: [
		{
			flex: 1
		}
	],

	/**
	 * @private
	 */
	src: Ext.BLANK_IMAGE_URL,

	updateImageSize: function (size) {
		if (!this.rendered) {
			this.on({ afterrender: this.updateImageSize.bind(this, size), single: true });
			return;
		}
		this.setSize(size, size);
	},

	updateImageId: function (imageId) {
		if (imageId) {
			this.updateSrc(this.src = 'system/readImage.downmedia?imageType=' + this.getImageType() + '&imageId=' + (imageId || null));
		}
	},

	updateSrc: function (src) {
		var	style = {
				backgroundImage: 'url(' + (src || this.src) + ')',
				backgroundSize: '100% 100%',
				backgroundPosition: null
			};

		// style.width = style.height = style.maxWidth = style.maxHeight = this.getImageSize() + 'px';
		this.setStyle(style);
	},

	attachImage: function (file) {

		var me = this, type, allowedTypes, msg;

		if (file) {

			allowedTypes = this.getAllowedImageTypes();

			if (allowedTypes[file.type && file.type.substring('image/'.length)]) {

				// me.setLoading();

				var reader = new FileReader();
				reader.onload = function (e) {

					var img = new Image();
					img.onload = function () {
						me.updateSrc(me.src = img.src);
						me.actualImgWidth = img.width;
						me.actualImgHeight = img.height;

						// me.updateImageHeight(img.height);

						me.fireEvent('imageReady', me, img);
						// me.setLoading(false);
					};

					img.src = e.target.result;
				};

				reader.readAsDataURL(file);
			} else {
				msg = '';
				for (type in allowedTypes) {
					// The config will have been prototype chained by now -> we cannot perform loop filtering
					//noinspection JSUnfilteredForInLoop
					msg += msg.length ? (', ' + type) : type;
				}
				BC.utils.MessageUtils.showWarning(Ext.String.format(SDSC.i18n.text.KEY46, msg));
			}
		}
	},

	updateImageFile: function (file) {
		if (file) {
			this.attachImage(file);
		} else {
			this.actualImgHeight = this.actualImgWidth = null;
			this.updateImageId(this.getImageId());
		}
	},

	updateCropData: function (cropData) {
		if (cropData) {
			var scale = this.getImageSize() / (cropData.width > cropData.height ? cropData.height : cropData.width);
			this.setStyle({
				backgroundSize: (this.actualImgWidth * scale >> 0) + 'px ' + (this.actualImgHeight * scale >> 0) + 'px',
				backgroundPosition: (-cropData.x * scale >> 0) + 'px ' + (-cropData.y * scale >> 0) + 'px'
			});
		} else {
			this.updateSrc();
		}
	}
});