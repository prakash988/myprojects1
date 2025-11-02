/**
 * TODO - add description
 *
 * @author vladislav.kostka
 * @since 16. 5. 2019
 */
Ext.define('SDSC.community.widgets.prize.PrizeAcceptanceDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscPrizeAcceptanceDialog',

	requires: [
		'BC.Button',
		'BC.field.DisplayField',
		'BC.field.NumberField',
		'BC.form.FormPanel',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'Ext.field.Radio',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'Ext.util.Format',
		'SDSC.i18n',
		'SDSC.modelGen.prize.PrizeAcceptanceDataOTOModel'
	],

	controller: 'sdscPrizeAcceptanceDialogController',
	viewModel: 'sdscPrizeAcceptanceDialogViewModel',

	listeners: {
		show: function () {
			this.lookupController().onShow(this.prizeId);
		}
	},

	layout: 'vbox',

	minWidth: 600,
	width: '40%',

	title: SDSC.i18n.text.GEWINN_BEARBEITEN,

	items: [
		{
			xtype: 'bcFormPanel',
			flex: { grow: 1 },
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			buttons: [
				BC.Button.createButtonSave({
					formBind: true,
					ui: 'action round',
					margin: '0 10 0 0',
					handler: 'onSave'
				}),
				BC.Button.createButtonCancel({
					ui: 'action round grey',
					handler: function (button) {
						button.up('bcDialogWindow').destroy();
					}
				})
			],

			items: [{

				xtype: 'container',
				padding: '0 10 0 0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcDisplayField',
						margin: '5 0',
						labelAlign: 'top',
						label: SDSC.i18n.text.GEWINNZUWEISUNG,
						cls: 'dialog-field-strong-text',
						metadata: SDSC.modelGen.prize.PrizeAcceptanceDataOTOModel.metadata.prizeName
					},
					{
						xtype: 'container',
						margin: '5 0',
						layout: {
							type: 'hbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'bcDisplayField',
								flex: { grow: 1 },
								labelAlign: 'top',
								label: SDSC.i18n.text.GEWONNEN_AM,
								cls: 'dialog-field-text',
								//metadata: SDSC.modelGen.prize.PrizeAcceptanceDataOTOModel.metadata.wonAt
								renderer: function (val) {
									val = BC.utils.DateUtils.formatDate(val, BC.utils.ComponentConstants.dateFormat.dateOnly);
									return val;
								},
								bind: {
									value: '{prizeData.wonAt}'
								}
							},
							{
								xtype: 'bcDisplayField',
								flex: { grow: 1 },
								labelAlign: 'top',
								label: SDSC.i18n.text.ABLEHNUNGSFRIST,
								cls: 'dialog-field-text',
								metadata: SDSC.modelGen.prize.PrizeAcceptanceDataOTOModel.metadata.refusalDeadline
							}]
					},
					{
						xtype: 'container',
						margin: '5 0',
						layout: {
							type: 'hbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'bcDisplayField',
								flex: { grow: 1 },
								labelAlign: 'top',
								label: SDSC.i18n.text.ANZAHL,
								cls: 'dialog-field-text',
								metadata: SDSC.modelGen.prize.PrizeAcceptanceDataOTOModel.metadata.count
							},
							{
								xtype: 'bcDisplayField',
								flex: { grow: 1 },
								labelAlign: 'top',
								cls: 'dialog-field-text',
								label: SDSC.i18n.text.EINZELWERT__BRUTTO_,
								renderer: function (val) {
									val = Ext.util.Format.number(val, BC.utils.ComponentConstants.numberFormat.decimalEuro);
									return val;
								},
								bind: {
									value: '{prizeData.price}'
								}
							},

							{
								xtype: 'bcDisplayField',
								flex: { grow: 1 },
								labelAlign: 'top',
								label: SDSC.i18n.text.GESAMTWERT__BRUTTO_,
								format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
								cls: 'dialog-field-text',
								//metadata: SDSC.modelGen.prize.PrizeAcceptanceDataOTOModel.metadata.totalPrice
								renderer: function (val) {
									val = Ext.util.Format.number(val, BC.utils.ComponentConstants.numberFormat.decimalEuro);
									return val;
								},
								bind: {
									value: '{prizeData.totalPrice}'
								}
							}]
					},
					{
						xtype: 'component',
						cls: 'section-separator',
						height: 2,
						margin: '20 20'
					},
					{
						xtype: 'container',
						margin: '5 0',
						html: SDSC.i18n.text.ENTSCHEIDEN_SIE_JETZT_UBER_DIESEN_GEWINN
					},
					{
						xtype: 'container',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						margin: '5 0',
						items: [
							{
								xtype: 'radiofield',
								name: 'prizeAcceptanceDecisionType',
								value: SDSC.EnumMetadata.prize.PrizeAcceptanceDecisionType.constants.ACCEPT.name,
								labelCls: 'x-label-el align-radio-label-middle',
								bodyAlign: 'start',
								boxLabel: SDSC.i18n.text.JA__ICH_MOCHTE_DEN_GEWINN_VOLLUMFANGLICH_ANNEHMEN_,
								bind: {
									hidden: '{!prizeAcceptanceDecisionType.ACCEPT}'
								},
								listeners: {
									check: 'onPrizeAcceptanceDecisionTypeChecked'
								}
							},
							{
								xtype: 'radiofield',
								name: 'prizeAcceptanceDecisionType',
								value: SDSC.EnumMetadata.prize.PrizeAcceptanceDecisionType.constants.REFUSE.name,
								labelCls: 'x-label-el align-radio-label-middle',
								bodyAlign: 'start',
								boxLabel: SDSC.i18n.text.NEIN__ICH_MOCHTE_DEN_GEWINN_VOLLUMFANGLICH_ABLEHNEN_,
								bind: {
									hidden: '{!prizeAcceptanceDecisionType.REFUSE}'
								},
								listeners: {
									check: 'onPrizeAcceptanceDecisionTypeChecked'
								}
							},
							{
								xtype: 'container',
								margin: '5 0',
								layout: {
									type: 'hbox',
									align: 'stretch'
								},
								bind: {
									hidden: '{!prizeAcceptanceDecisionType.PARTIAL_ACCEPTANCE}'
								},
								items: [
									{
										xtype: 'radiofield',
										name: 'prizeAcceptanceDecisionType',
										value: SDSC.EnumMetadata.prize.PrizeAcceptanceDecisionType.constants.PARTIAL_ACCEPTANCE.name,
										labelCls: 'x-label-el align-radio-label-middle',
										bodyAlign: 'start',
										boxLabel: SDSC.i18n.text.ICH_MOCHTE_LEDIGLICH,
										listeners: {
											check: 'onPrizeAcceptanceDecisionTypeChecked'
										}
									},
									{
										xtype: 'bcNumberField',
										name: 'acceptedPrizeCount',
										reference: 'refAcceptedPrizeCount',
										margin: '0 0 0 5',
										width: 80,
										minValue: 1,
										bind: {
											maxValue: '{prizeData.count - 1}'
										}
									},
									{
										xtype: 'container',
										padding: '5 0 0 5',
										html: '<span>' + SDSC.i18n.text.KEY17 + '</span>'
									},
									{
										xtype: 'container',
										padding: '5 0 0 5',
										bind: {
											html: '<span>' + '{prizeData.count}' + '</span>'
										}
									},
									{
										xtype: 'container',
										padding: '5 0 0 5',
										html: '<span>' + SDSC.i18n.text.GEWINNTEILEN_ANNEHMEN + '</span>'
									}
								]
							}]
					}]
			}]
		}
	]
});
