/**
 * Prize selection container
 *
 * @author simon.kohout
 * @since 11.08.2017
 */
Ext.define('SDSC.component.slotmachine.prize.PrizeSelectionContainer', {
	extend: 'Ext.form.RadioGroup',
	alias: 'widget.sdscPrizeSelectionContainer',

	requires: [
		'Ext.layout.container.HBox'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'Ext.tip.ToolTip'
	],


	config: {
		prizeList: undefined
	},

	layout: {
		type: 'hbox',
		pack: 'center',
		align: 'stretch'
	},

	scrollable: true,

	imageHeight: 150,

	imageWidth: 150,

	updatePrizeList: function (prizeList) {

		this.removeAll(true);

		if (!prizeList) {
			return;
		}

		var enabledPlName = BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
			modeBehaviour,
			selectedPrize,
			/** @type SDSC.lottery.slotmachine.SlotMachinePrizeOTO*/
			prize;

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {


			this.removeAll(true);

			for (var i = 0; i < prizeList.length; i++) {
				prize = prizeList[i];

				modeBehaviour = prize.prizeSelectionPermissionLevel === enabledPlName
					? BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;

				if (prize.selected === true) {
					selectedPrize = prize;
				}

				this.add({
					xtype: 'radiofield',
					boxLabelCls: 'prizeSelectionRadioBoxLabel',
					modeBehavior: modeBehaviour,
					margin: '0 10 0 10',
					boxLabel: this.resolveLabel(prize),
					inputValue: prize,
					listeners: {
						afterrender: function (c) {
							var description = prize.prizeDescription;
							if (description) {
								Ext.create('Ext.tip.ToolTip', {
									target: c,
									html: description
								});
							}
						}
					}
				});
			}

		}, this);

		if (selectedPrize) {
			this.setValue(selectedPrize);
		}
	},

	/**
	 *
	 * @param {SDSC.lottery.slotmachine.SlotMachinePrizeOTO} prize
	 * @returns {string}
	 */
	resolveLabel: function (prize) {
		var width = this.imageWidth || 150,
			height = this.imageHeight || 100,
			containerHeight = height - 1,
			name = prize.prizeName,
			label = '<div align="center" style="width:' + width + 'px;height:' + containerHeight + 'px"><img style="width:' + width + 'px;height:' + height + 'px" src="system/readImage.downmedia?imageId=' + prize.prizeImageId + '">';
		if (name) {
			label += '<br>' + prize.prizeName;
		}
		label += '</div>';

		return label;
	}

});