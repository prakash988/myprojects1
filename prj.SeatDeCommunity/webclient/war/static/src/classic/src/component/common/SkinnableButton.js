/**
 * Skinable button
 *
 * @author simon.kohout
 * @since 03.08.2017
 */
Ext.define('SDSC.component.common.SkinnableButton', {
	extend: 'Ext.Button',
	alias: 'widget.sdscSkinnableButton',
	mixins: ['SDSC.mixin.SkinMixin'],


	config: {
		toggleBackgroundImageId: undefined,
		disableBackgroundImageId: undefined,

		toggleBackgroundImage: undefined,
		disableBackgroundImage: undefined
	},

	autoEl: 'div',

	ui: 'skinnable-button-ui',

	disabledCls: 'skinnable-button-disabled',

	maskOnDisable: false,
	enableToggle: true,

	minWidth: 128,
	minHeight: 54,

	/**
	 *
	 * @param {SDSC.lottery.slotmachine.ButtonSkinOTO} skinConfig
	 */
	updateSkinConfig: function (skinConfig) {
		if (Ext.isObject(skinConfig)) {
			this.setComponentPosition(skinConfig);
			this.setBackgroundColor(skinConfig.backgroundColor);
			this.setBackgroundImageId(skinConfig.backgroundImageId);
			this.setToggleBackgroundImageId(skinConfig.pressedBackgroundImageId);
			this.setDisableBackgroundImageId(skinConfig.disabledBackgroundImageId);

			this.resolveImageBackground();
		}
	},

	updateToggleBackgroundImageId: function (imageId) {
		var me = this,
			image = me.createImage(imageId);

		me.setToggleBackgroundImage(image);
	},

	updateDisableBackgroundImageId: function (imageId) {
		var me = this,
			image = me.createImage(imageId);

		me.setDisableBackgroundImage(image);
	},

	resolveImageBackground: function () {

		var me = this,
			pressed = me.pressed,
			disabled = me.isDisabled(),
			toggleBackground = me.getToggleBackgroundImage(),
			disabledBackground = me.getDisableBackgroundImage(),
			background = me.getBackgroundImage();

		if (pressed) {
			me.updateSrc(null, toggleBackground);
		} else if (disabled) {
			me.updateSrc(null, disabledBackground);
		} else {
			me.updateSrc(null, background);
		}

	},

	initComponent: function () {
		this.callParent(arguments);

		this.on('toggle', this.resolveImageBackground);
		this.on('disable', this.resolveImageBackground);
		this.on('enable', this.resolveImageBackground);
	}
});