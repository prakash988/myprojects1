/**
 * Image Container
 *
 * @author vladislav.kostka
 * @since 29. 4. 2019
 */
Ext.define('SDSC.view.component.ImageContainer', {
	extend: 'Ext.Container',
	alias: 'widget.sdscImageContainer',

	requires: [
		'Ext.container.Container'
	],

	config: {
		/**
		 * @cfg {String} imageType {@link SDSC.EnumMetadata.resource.ImageType.constants}
		 */
		imageType: SDSC.EnumMetadata.resource.ImageType.constants.ORIGINAL.name,
		/**
		 * @cfg {Object} imageInfo {@link SDSC.resource.ImageInfoOTO}
		 */
		imageInfo: null,

		imageParent: null,

		imageRatio: null,

		imageBackgroundColor: 'black',

		cssCursor: 'cursor',

		elWidth: null,

		elHeight: null
	},

	/**
	 * @private
	 */
	src: Ext.BLANK_IMAGE_URL,

	listeners: {
		resize: {
			fn: function (el) {
				var info = this.getImageInfo();
				if (info) {
					this.updateImageInfo(info);
				}
			}
		},
	},

	initialize: function () {
		var me = this;
		me.reference = me.setupReference(me.reference);
		me.callParent();

		if (me.hasListeners.click) {
			me.setCssCursor('pointer');
			me.el.on('click', me.fireClick, me);
		}

		if (me.getImageParent() && me.getImageRatio()) {
			var width = me.up(me.getImageParent()).bodyElement.dom.clientWidth - 40;
			var height = (width * me.getImageRatio());
			me.setElWidth(width);
			me.setElHeight(height);
		}
	},

	fireClick: function () {
		this.fireEvent('click', this);
	},

	updateImageInfo: function (info) {
		if (info) {
			var bcgSize = 'auto';
			var elWidth = this.getWidth() ? this.getWidth() : this.getElWidth();
			var elHeight = this.getHeight() ? this.getHeight() : this.getElHeight();
			var imageTypes = SDSC.EnumMetadata.resource.ImageType.constants;
			var currImageType = imageTypes[this.getImageType()];
			var imgWidth = (currImageType && currImageType.width && currImageType.width > 0 && currImageType.width < info.width) ? currImageType.width : info.width;
			var imgHeight = (currImageType && currImageType.height && currImageType.height > 0 && currImageType.height < info.height) ? currImageType.height : info.height;
			if (imgWidth > elWidth || imgHeight > elHeight)
				bcgSize = 'contain';
			this.updateSrc(this.src = 'system/readImage.downmedia?imageType=' + this.getImageType() + '&imageId=' + (info.imageId || null), bcgSize);
		}
	},

	updateSrc: function (src, bcgSize) {
		var me = this;
		var downloadingImage = new Image();
		me.setMasked({ xtype: 'loadmask', message: '' });

		var style = {
			backgroundImage: 'url(' + (src || me.src) + ')',
			backgroundSize: bcgSize,
			backgroundPosition: 'center',
			backgroundRepeat: 'no-repeat',
			cursor: me.getCssCursor(),
			backgroundColor: me.getImageBackgroundColor()
		};

		if (me.getElWidth() && me.getElHeight()) {
			style['width'] = me.getElWidth() + 'px';
			style['height'] = me.getElHeight() + 'px';
		}

		downloadingImage.onload = function () {
			if (!me.destroyed) {
				if (me.el) {
					me.setStyle(style);
				} else {
					me.on({
						render: function () {
							me.setStyle(style);
						},
						single: true
					});
				}
				me.unmask();
			}
		};
		downloadingImage.src = src;
	}
});