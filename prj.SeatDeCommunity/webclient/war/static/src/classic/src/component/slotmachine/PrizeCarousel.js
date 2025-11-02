/**
 * Prize carousel
 *
 * @author simon.kohout
 * @since 09.08.2017
 */
Ext.define('SDSC.component.slotmachine.PrizeCarousel', {
	extend: 'BC.component.carousel.Carousel',
	alias: 'widget.sdscPrizeCarousel',

	uses: [
		'BC.utils.CommonUtils',
		'Ext.container.Container',
		'Ext.layout.container.Absolute',
		'Ext.layout.container.VBox',
		'SDSC.component.common.SkinnablePanel'
	],

	config: {
		/**
		 * @type(SDSC.lottery.slotmachine.SlotMachinePrizeOverviewOTO)
		 */
		prizeData: undefined

	},

	/**
	 * Configuration for prize image - component must have sdscSkinMixin
	 */
	prizeIconConfig: {
		xtype: 'sdscSkinnablePanel',
		width: '100%',
		height: '100%'
	},

	/**
	 * Style configuration for info fields
	 */
	infoFieldStyle: {
		color: 'red'
	},

	/**
	 *
	 * @param {SDSC.lottery.slotmachine.SlotMachinePrizeOverviewOTO} prizeData
	 */
	updatePrizeData: function (prizeData) {

		if (!prizeData) {
			return;
		}

		var me = this,
			tabList = prizeData.slotMachinePrizeOverviewList;

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			me.removeAll();

			me.setVisibleNavigation(tabList.length > 1);

			for (var i = 0; i < tabList.length; i++) {

				/**
				 * @type SDSC.lottery.slotmachine.SlotMachinePrizeOverviewOTO
				 */
				var tabData = tabList[i],
					prizeIconList = tabData.prizeList,
					infoPanel = me.createPrizeInfoContainer(tabData),
					prizeConfig = me.prizeIconConfig,
					items = [],
					/** @type SDSC.lottery.slotmachine.SlotMachinePrizeImageOTO */
					prizeIcon;


				items.push(infoPanel);

				if (prizeIconList) {
					for (var j = 0; j < prizeIconList.length; j++) {
						prizeIcon = prizeIconList[j];

						items.push(Ext.apply({}, {
							skinConfig: prizeIcon,
							width: prizeIcon.width,
							height: prizeIcon.height
						}, prizeConfig));
					}
				}

				me.add({
					xtype: 'sdscSkinnablePanel',
					layout: 'absolute',
					backgroundImageId: tabData.backroundImageId,
					items: items
				});
			}
		})
	},

	/**
	 *
	 * @param  {SDSC.lottery.slotmachine.SlotMachinePrizeOverviewOTO} tabData
	 */
	createPrizeInfoContainer: function (tabData) {

		var fieldStyle = this.infoFieldStyle || {};

		return {
			xtype: 'container',
			cls: 'slotMachinePanel',
			margin: '20 0 0 140',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			defaults: {
				style: fieldStyle
			},
			items: [{
				xtype: 'box',
				html: tabData.title
			}, {
				xtype: 'box',
				margin: '10 0 0 0',
				html: tabData.subtitle
			}, {
				xtype: 'box',
				html: tabData.description
			}]
		}

	}
});