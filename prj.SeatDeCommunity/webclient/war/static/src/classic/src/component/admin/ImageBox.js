/**
 * Image Box
 *
 * @author Divya Sharma
 * @since 23-08-2017
 */
Ext.define('SDSC.component.admin.ImageBox', {
	extend: 'Ext.Container',
	alias: 'widget.sdscImageBox',

	requires: [
		'Ext.container.Container',
		'SDSC.i18n'
	],

	uses: [
		'BC.utils.MessageUtils'
	],

	publishes: { imageFile: 1 },

	config: {
		/**
		 * @cfg {String} imageId
		 */
		imageId: undefined,
		/**
		 * @cfg {String} imageType {@link SDSC.EnumMetadata.resource.ImageType.constants}
		 */
		imageType: SDSC.EnumMetadata.resource.ImageType.constants.ORIGINAL.name,
		/**
		 * @cfg {Number} imageHeight
		 */
		imageHeight: 'auto',
		/**
		 * @cfg {Number} imageWidth
		 */
		imageWidth: 262,
		/**
		 * @cfg {Boolean} allowImageDrop
		 */
		allowImageDrop: false,
		/**
		 * @cfg {String} hoverCls
		 */
		hoverCls: 'fa fa-circle fa-size-100px fa-color-green',
		/**
		 * @cfg {Object} allowedImageTypes
		 */
		allowedImageTypes: { jpeg: 1, jpg: 1, png: 1, gif: 1, ico: 1 },
		/**
		 * @cfg {File} imageFile
		 */
		imageFile: undefined,
		/**
		 * @cfg {Object} cropData crop data to use for image cropping (x, y, width, height)
		 */
		cropData: undefined
	},

	/**
	 * @private
	 */
	src: Ext.BLANK_IMAGE_URL,
	/**
	 * @private
	 */
	actualImgWidth: null,
	/**
	 * @private
	 */
	actualImgHeight: null,

	listeners: {
		afterrender: function (me) {

			var dropWindow = me.getEl().dom;

			dropWindow.addEventListener('dragenter', function (e) {
				e.preventDefault();
				if (me.getAllowImageDrop()) {
					// e.dataTransfer.dropEffect = 'none';
				}
			}, false);

			dropWindow.addEventListener('dragover', function (e) {
				e.preventDefault();
				if (me.getAllowImageDrop()) {
					me.addCls(me.getHoverCls());
				}
			});

			dropWindow.addEventListener('drop', function (e) {
				e.preventDefault();
				me.removeCls(me.getHoverCls());
				if (me.getAllowImageDrop()) {
					me.attachImage(e.dataTransfer.files[0]);
					me.publishState('imageFile', e.dataTransfer.files[0]);
				}
			}, false);


			dropWindow.addEventListener('dragleave', function () {
				me.removeCls(me.getHoverCls());
			}, false);

			me.setLoading(false);
		},

		beforerender: function (me) {
			me.setLoading(true);
		}
	},

	attachImage: function (file) {

		var me = this, type, allowedTypes, msg;

		if (file) {

			allowedTypes = this.getAllowedImageTypes();

			if (allowedTypes[file.type && file.type.substring('image/'.length)]) {

				me.setLoading();

				var reader = new FileReader();
				reader.onload = function (e) {

					var img = new Image();
					img.onload = function () {
						me.updateSrc(me.src = img.src);
						me.actualImgWidth = img.width;
						me.actualImgHeight = img.height;
						me.updateImageHeight(img.height);
						me.fireEvent('imageReady', me, img);
						me.setLoading(false);
					};

					img.src = e.target.result;
				};

				reader.readAsDataURL(file);
			}
			else {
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
		}
		else {
			this.actualImgHeight = this.actualImgWidth = null;
			this.updateImageId(this.getImageId());
		}
	},

	updateImageId: function (imageId) {
		if (imageId) {
			this.updateSrc(this.src = 'system/readImage.downmedia?imageType=' + this.getImageType() + '&imageId=' + (imageId || null));
		}
	},

	updateImageHeight: function (height) {
		this.setHeight(height);

	},

	updateImageWidth: function (width) {
		this.setWidth(width);
	},

	updateSrc: function (src) {

		var style = {
			backgroundImage: 'url(' + (src || this.src) + ')',
			backgroundSize: '100% 100%',
			backgroundPosition: null
		};

		this.setStyle(style);
	}
});