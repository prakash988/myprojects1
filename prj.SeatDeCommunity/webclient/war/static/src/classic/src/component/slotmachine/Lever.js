/**
 * Lever
 *
 * @author simon.kohout
 * @since 07.08.2017
 */
Ext.define('SDSC.component.slotmachine.Lever', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscLever',


	mixins: ['SDSC.mixin.SkinMixin'],

	config: {
		/**
		 * @config Indicator of the component state (animationRunning=true => animated background is active)
		 */
		animationRunning: false,

		/**
		 * @config Identifier of the animated background image
		 */
		animatedBackgroundImageId: undefined,

		/**
		 * @config {Image} Animated background image
		 */
		animatedBackgroundImage: undefined
	},

	bodyStyle: 'background:transparent;',

	/**
	 *
	 * @param {SDSC.lottery.slotmachine.SlotMachineLeverOTO} skinConfig
	 */
	updateSkinConfig: function (skinConfig) {
		if (Ext.isObject(skinConfig)) {
			this.setComponentPosition(skinConfig);
			this.setBackgroundColor(skinConfig.backgroundColor);
			this.setBackgroundImageId(skinConfig.backgroundImageId);
			this.setAnimatedBackgroundImageId(skinConfig.animatedBackgroundImageId);
		}
	},


	updateAnimatedBackgroundImageId: function (imageId) {
		var me = this,
			image = me.createImage(imageId);

		me.setAnimatedBackgroundImage(image);
	},

	updateBackgroundImage: function (image) {
		this.resolveBackground();
	},

	updateAnimatedBackgroundImage: function (image) {
		this.resolveBackground();
	},

	updateAnimationRunning: function (running) {
		this.resolveBackground();
		if (!running) {
			var image = this.getAnimatedBackgroundImage(),
				imageId = this.getAnimatedBackgroundImageId(),
				url = this.resolveImageUrl(imageId);
			if (image) {
				// we have to force the reload of gif
				image.src = url + "&x=" + Math.random();
			}
		}
	},

	resolveBackground: function () {
		var me = this,
			running = me.getAnimationRunning(),
			dynamicImage = me.getAnimatedBackgroundImage(),
			staticImage = me.getBackgroundImage();

		if (!dynamicImage && !staticImage) {
			return;
		}

		if (running) {
			me.updateSrc(null, null, this.resolveImageUrl(me.getAnimatedBackgroundImageId()) + "&x=" + Math.random());
		} else {
			me.updateSrc(null, staticImage);
		}
	}

});