/**
 * Skin mixin
 *
 * @author simon.kohout
 * @since 31.07.2017
 */
Ext.define('SDSC.mixin.SkinMixin', {
	extend: 'Ext.Mixin',

	config: {

		/**
		 * @config Image type
		 */
		imageType: SDSC.EnumMetadata.resource.ImageType.constants.ORIGINAL.name,

		/**
		 * @config Identifier of the background image
		 */
		backgroundImageId: undefined,

		/**
		 * @config {Image} background image
		 */
		backgroundImage: undefined,

		/**
		 * @config {String} background color
		 */
		backgroundColor: undefined,

		/**
		 * x,y {Object} coords (componentPosition.x , componentPosition.y)
		 */
		componentPosition: undefined,

		/**
		 * @type{SDSC.lottery.slotmachine.ComponentSkinOTO} skin config
		 */
		skinConfig: undefined
	},

	mixinConfig: {
		before: {
			constructor: 'onBeforeConstruct'
		}
	},

	onBeforeConstruct: function () {
		if (!this.isComponent) {
			throw 'SDSC.mixin.SkinMixin` can be used only with component classes!';
		}
	},

	resolveImageUrl: function (imageId) {
		var imageType = this.getImageType(),
			imageTypeParam = imageType ? '&imageType=' + imageType : '';
		return imageId ? 'system/readImage.downmedia?imageId=' + imageId + imageTypeParam : Ext.BLANK_IMAGE_URL;
	},

	createImage: function (imageId) {
		var image = new Image();
		image.src = this.resolveImageUrl(imageId);
		return image;
	},

	updateSrc: function (imageId, image, url) {
		var src,
			style;

		if (url) {
			src = url;
		} else if (image) {
			src = image.src;
		} else if (imageId) {
			src = this.resolveImageUrl(imageId)
		} else {
			src = Ext.BLANK_IMAGE_URL;
		}

		style = {
			backgroundImage: 'url(' + src + ')',
			backgroundSize: '100% 100%',
			backgroundPosition: null
		};

		this.setStyle(style);
	},

	updateBackgroundImageId: function (imageId) {
		var me = this,
			image = me.createImage(imageId);

		me.setBackgroundImage(image);
	},

	updateBackgroundImage: function (image) {
		this.updateSrc(null, image);
	},

	updateBackgroundColor: function (color) {
		var style = {
			backgroundColor: color
		};

		this.setStyle(style);
	},

	applyComponentPosition: function (positionConfig) {

		if (Ext.isArray(positionConfig)) {
			return positionConfig;
		}
		if (Ext.isObject(positionConfig) && positionConfig.x && positionConfig.y) {
			var position = [];
			position.push(positionConfig.x);
			position.push(positionConfig.y);

			return position;
		}
	},

	updateComponentPosition: function (position) {
		this.setPosition(position);
	},

	/**
	 *
	 * @param {SDSC.lottery.slotmachine.ComponentSkinOTO} skinConfig
	 */
	updateSkinConfig: function (skinConfig) {
		if (Ext.isObject(skinConfig)) {
			this.setComponentPosition(skinConfig);
			this.setBackgroundColor(skinConfig.backgroundColor);
			this.setBackgroundImageId(skinConfig.backgroundImageId);
		}
	}


});
