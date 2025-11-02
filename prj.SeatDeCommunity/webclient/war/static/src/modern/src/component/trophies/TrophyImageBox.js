/**
 *
 * @author adam.dressler
 * @since 15.11.2018
 */
Ext.define('SDSC.component.trophies.TrophyImageBox', {
	extend: 'Ext.Container',
	alias: 'widget.sdscTrophyImageBox',

	requires: [
		'Ext.layout.VBox',
		'Ext.tip.ToolTip',
		'Ext.util.Base64'
	],

	config: {
		/**
		 * @cfg {String} memberImageId
		 */
		imageId: undefined,

		/**
		 * @cfg {Number} imageSize
		 */
		imageSize: 150,

		/**
		 * @cfg {String} imageType {@link SDSC.EnumMetadata.resource.ImageType.constants}
		 */
		imageType: SDSC.EnumMetadata.resource.ImageType.constants.ORIGINAL.name,

		/**
		 * @cfg {String} trophyStepId
		 */
		trophyStepId: null,

		/**
		 * @cfg {String} trophyName
		 */
		trophyName: '',

		/**
		 * @cfg {Boolean} isGray
		 */
		isGray: false
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	cls: 'trophy-image-box trophy-image-grey',

	listeners: {
		painted: function () {
			var me = this;
			this.el.dom.onclick = function () {
				me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.TROPHIES.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode(
					{
						trophyStepId: me.getTrophyStepId()
					}
				)), true);
			}
		}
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
		this.down('#onlineIndicator').getEl().setStyle('font-size', (size >> 3) + 'px');
		this.down('#contactButtonsContainer').items.each(function (item) {
			item.getEl().setStyle('font-size', (size >> 1) + 'px');
		});
	},

	updateImageId: function (imageId) {
		if (imageId) {
			this.updateSrc(this.src = 'system/readImage.downmedia?imageType=' + this.getImageType() + '&imageId=' + (imageId || null));
		}
	},

	updateSrc: function (src) {
		var style = {
			backgroundImage: 'url(' + (src || this.src) + ')',
			backgroundSize: '100% 100%',
			backgroundPosition: null,
			cursor: 'pointer',
			'margin-bottom': '20px',
			width: '90px',
			'max-width': '90px',
			height: '110px',
			'max-height': '110px'
		};

		// style.width = style.height = style.maxWidth = style.maxHeight = this.getImageSize() + 'px';
		this.setStyle(style);
	},

	updateTrophyName: function (trophyName) {
		if (trophyName){
			this.setTooltip({
				xtype: 'tooltip',
				html: trophyName,
				align: 'tr-l',
				cls: 'sdsc-tooltip'
			});
		}
	},

	updateIsGray: function(isGray){
		if (isGray){
			this.addCls('trophy-image-grey');
		} else {
			this.removeCls('trophy-image-grey');
		}
	}
});