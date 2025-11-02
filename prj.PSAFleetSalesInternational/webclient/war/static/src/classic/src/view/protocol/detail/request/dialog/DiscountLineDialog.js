/**
 * Discount Line Dialog
 *
 * @author priyanka.khatawte
 * @since 07-12-2020
 */
Ext.define('PSAFS.view.protocol.detail.request.dialog.DiscountLineDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsDiscountLineDialog',

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextArea',
		'BC.modelGen.LocalizedEnumOTOModel',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.Table',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel',
		'PSAFS.view.protocol.detail.request.dialog.DiscountLineDialogController',
		'PSAFS.view.protocol.detail.request.dialog.DiscountLineDialogViewModel'
	],

	viewModel: { type: 'psafsDiscountLineDialogViewModel' },
	controller: 'psafsDiscountLineDialogController',

	/**
	 * @event dialogdatachanged
	 * @param {PSAFS.protocol.request.ProtocolRequestCarModelDetailOTO} arg
	 */

	width: 575,
	title: PSAFS.i18n.text.MODIFY_DISCOUNT_LINE,
	validateOnShow: true,
	modal: true,
	autoMaxHeight: true,
	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bindToRecord: 'ProtocolRequestCarModelDetailData',
		scrollable: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onOk',
				formBind: true
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onClose'
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		items: [
			{
				xtype: 'container',
				layout: 'hbox',
				defaults: {
					xtype: 'bcDisplayField',
					fieldStyle: 'font-weight: bold;'
				},
				items: [
					{
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.carModelCode,
						flex: 1
					},
					{
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.carModelName,
						flex: 2
					}
				]
			},
			{
				xtype: 'container',
				layout: 'hbox',
				defaults: {
					xtype: 'bcDisplayField',
					fieldStyle: 'font-weight: bold; color:red;'
				},
				bind: {
					permissionLevel: '{ProtocolRequestCarModelDetailData.followupCarModelPermissionLevel}'
				},
				items: [
					{
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.followupCarModelCode,
						flex: 1,
						bind: {
							tooltip: '{followupCarModelTooltip}'
						}
					},
					{
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.followupCarModelName,
						flex: 2,
						bind: {
							tooltip: '{followupCarModelTooltip}'
						}
					}
				]
			},
			{
				xtype: 'fieldcontainer',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 170,
					width: 260
				},
				items: [
					{
						fieldLabel: PSAFS.i18n.text.CURRENT_VOLUME,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.currentCarCount
					},
					{
						fieldLabel: PSAFS.i18n.text.CURRENT_DISCOUNT,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.currentDiscount,
						margin: '0 0 0 30',
						renderer: 'discountRenderer'
					}
				]
			},
			{
				xtype: 'fieldcontainer',
				layout: {
					type: 'table',
					columns: 2
				},
				defaults: {
					xtype: 'bcNumberField',
					labelWidth: 180,
					labelAlign: 'top',
					width: 260
				},
				items: [
					{
						fieldLabel: PSAFS.i18n.text.NEW_VOLUME,
						reference: 'carCountRequired',
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.requestedCarCount,
						listeners: {
							change: 'requestedCarCountChange'
						},
						bind: {
							permissionLevel: '{ProtocolRequestCarModelDetailData.carCountPermissionLevel}'
						}
					},
					{
						fieldLabel: PSAFS.i18n.text.NEW_DISCOUNT,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.requestedDiscount,
						decimals: 1,
						margin: '0 0 0 30',
						renderer: 'discountRenderer',
						listeners: {
							change: 'requestedDiscountChange'
						},
						bind: {
							permissionLevel: '{ProtocolRequestCarModelDetailData.discountPermissionLevel}'
						}
					}
				]
			},
			{
				xtype: 'fieldcontainer',
				layout: {
					type: 'table',
					columns: 2
				},
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 190,
					width: 260
				},
				items: [
					{
						fieldLabel: PSAFS.i18n.text.ORIGINAL_REQUESTED_VOLUME,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.originalRequestedCarCount,
						bind: {
							permissionLevel: '{ProtocolRequestCarModelDetailData.originalRequestedCarCountPermissionLevel}'
						}
					},
					{
						fieldLabel: PSAFS.i18n.text.ORIGINAL_REQUESTED_DISCOUNT,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.originalRequestedDiscount,
						margin: '0 0 0 30',
						renderer: 'discountRenderer',
						bind: {
							permissionLevel: '{ProtocolRequestCarModelDetailData.originalRequestedCarCountPermissionLevel}'
						}
					},
					{},
					{
						fieldLabel: PSAFS.i18n.text.BASE_CONDITION_DISCOUNT,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.defaultDiscount,
						margin: '0 0 0 30',
						renderer: 'discountRenderer'
					}
				]
			},
			{
				xtype: 'fieldcontainer',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				defaults: {
					labelWidth: 285,
					width: 550
				},
				items: [
					{
						xtype: 'bcLocalizedEnumCombo',
						fieldLabel: PSAFS.i18n.text.protocol.detail.request.dialog.DiscountLineDialog.REQUESTEDDISCOUNTTYPE,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.requestedDiscountType,
						enumName: PSAFS.EnumMetadata.protocol.DiscountType.systemName,
						forceSelection: true,
						bind: {
							permissionLevel: '{ProtocolRequestCarModelDetailData.discountTypePermissionLevel}'
						},
						listeners: {
							change: 'requestedDiscountTypeChange'
						}
					}
				]
			},
			{
				xtype: 'fieldcontainer',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 205,
					width: 260
				},
				items: [
					{
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.currentDealerRestMarginAmount,
						bind: {
							fieldLabel: '{currentDealerRestMarginAmountFieldLabel}'
						}
					},
					{
						fieldLabel: PSAFS.i18n.text.protocol.detail.request.dialog.DiscountLineDialog.CURRENTDELAERRESTMARGINAMOUNT,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.currentDealerRestMargin,
						margin: '0 0 0 30',
						renderer: 'discountRenderer'
					}
				]
			},
			{
				xtype: 'fieldcontainer',
				layout: {
					type: 'table',
					columns: 2
				},
				defaults: {
					xtype: 'bcNumberField',
					labelWidth: 180,
					labelAlign: 'top',
					width: 260
				},
				items: [
					{
						fieldLabel: PSAFS.i18n.text.protocol.detail.request.dialog.DiscountLineDialog.REQUESTEDDELAERRESTMARGINAMOUNT,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.requestedDealerRestMarginAmount,
						listeners: {
							change: 'requestedDealerRestMarginAmountChange'
						},
						bind: {
							permissionLevel: '{ProtocolRequestCarModelDetailData.dealerRestMarginAmountPermissionLevel}',
							fieldLabel: '{requestedDealerRestMarginAmountFieldLabel}'
						}
					},
					{
						fieldLabel: PSAFS.i18n.text.protocol.detail.request.dialog.DiscountLineDialog.REQUESTEDDELAERRESTMARGIN,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.requestedDealerRestMargin,
						decimals: 1,
						margin: '0 0 0 30',
						renderer: 'discountRenderer',
						listeners: {
							change: 'requestedDealerRestMarginChange'
						},
						bind: {
							permissionLevel: '{ProtocolRequestCarModelDetailData.dealerRestMarginPermissionLevel}'
						}
					}
				]
			},
			{
				xtype: 'container',
				layout: {
					type: 'table',
					columns: 2
				},
				items: [
					{
						xtype: 'box',
						padding: '7px 0 0 2px',
						style: 'font-weight: bold;',
						bind: {
							html: '{carModelDataValue}'
						}
					}
				]
			},
			{
				xtype: 'fieldcontainer',
				layout: {
					type: 'table',
					columns: 2
				},
				items: [
					{
						xtype: 'bcTextArea',
						labelAlign: 'top',
						width: 550,
						labelWidth: 120,
						fieldLabel: PSAFS.i18n.text.COMMENT,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.comment
					}
				]
			},
			{
				xtype: 'container',
				layout: {
					type: 'table',
					columns: 3
				},
				items: [
					{
						xtype: 'bcDateField',
						fieldLabel: PSAFS.i18n.text.VALID_FROM,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.validSince,
						reference: 'validSinceField',
						labelAlign: 'top',
						disabled: true,
						bind: {
							minValue: '{ProtocolRequestCarModelDetailData.minimalValidSince}',
							maxValue: '{ProtocolRequestCarModelDetailData.maximalValidSince}',
							width: '{validSinceFieldWidth}'
						},
						listeners: {
							select: 'validSinceSelected'
						},
						width: 260
					},
					{
						xtype: 'button',
						text: PSAFS.i18n.text.protocol.request.discountLineDialog.validSince.MODIFY_BUTTON_TEXT,
						bind: {
							behavior: '{validSinceButtonBehavior}',
							pressed: '{ProtocolRequestCarModelDetailData.validSinceManual}'
						},
						listeners: {
							toggle: 'onValidSinceToggle'
						},
						enableToggle: true,
						formLine: true,
						hidden: true,
						ui: 'action-button-red',
						margin: '24 0 0 4',
						style: 'top: 1px',
						width: 90,
					},
					{
						xtype: 'bcDateField',
						fieldLabel: PSAFS.i18n.text.VALID_TILL,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.validUntil,
						reference: 'validUntilReference',
						labelWidth: 100,
						labelAlign: 'top',
						width: 260,
						margin: '0 0 0 30',
						bind: {
							minValue: '{ProtocolRequestCarModelDetailData.minimalValidUntil}',
							maxValue: '{ProtocolRequestCarModelDetailData.maximalValidUntil}',
							permissionLevel: '{ProtocolRequestCarModelDetailData.validUntilPermissionLevel}',
							fieldStyle: '{validUntilFieldStyle}'
						},
						listeners: {
							select: 'validUntilSelected'
						}
					}
				]
			},
			{
				xtype: 'fieldcontainer',
				layout: {
					type: 'table',
					columns: 2
				},
				labelAlign: 'top',
				fieldLabel: PSAFS.i18n.text.SYSTEM_INFO,
				width: 300,
				padding: '5px 0 0 0',
				items: [
					{
						xtype: 'box',
						padding: '0 0 0 2px',
						reference: 'systemInfoNull',
						bind: {
							html: '{systemInfo}'
						}
					},
					{
						xtype: 'container',
						layout: {
							type: 'vbox'
						},
						reference: 'systemInfoBoxReference',
						style: 'border: 1px solid red',
						hidden: true,
						width: 550,
						items: [
							{
								xtype: 'box',
								scrollable: true,
								padding: '5px 0 0 2px',
								width: 550,
								bind: {
									html: '{infoMessageList}'
								}
							},
							{
								xtype: 'box',
								scrollable: true,
								padding: '5px 0 0 2px',
								bind: {
									html: '{conflictMessageList}'
								}
							},
							{
								xtype: 'container',
								bind: {
									permissionLevel: '{conflictSolutionTypePermission}'
								},
								padding: '0 0 0 2px',
								items: [
									{
										xtype: 'box',
										padding: '5px 0 0 0',
										html: PSAFS.i18n.text.DO_YOU_WANT_TO_MERGE_YOUR_REQUEST_WITH_OTHERS_OR_DO_YOU_WANT_TO_FIT_IT_IN_
									},
									{
										xtype: 'bcRadioGroup',
										reference: 'conflictSolutionTypeRadioGroup',
										allowBlank: false,
										layout: {
											type: 'hbox',
											align: 'stretch'
										},
										bind: {
											value: '{conflictSolutionType}'
										},
										dataPropertyName: BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
										items: [
											{
												boxLabel: PSAFS.i18n.text.discountLineDialog.conflictSolutionType.MERGE,
												defaultBindProperty: null,
												inputValue: PSAFS.EnumMetadata.protocol.request.ProtocolRequestCarModelConflictSolutionType.constants.MERGE.name,
												listeners: {
													change: 'onRadioChange'
												}
											},
											{
												boxLabel: PSAFS.i18n.text.discountLineDialog.conflictSolutionType.FIT,
												padding: '0 0 0 260',
												defaultBindProperty: null,
												inputValue: PSAFS.EnumMetadata.protocol.request.ProtocolRequestCarModelConflictSolutionType.constants.FIT_IN.name,
												listeners: {
													change: 'onRadioChange'
												}
											}
										]
									},
									{
										xtype: 'box',
										bind: {
											html: '{conflictSolutionMessage}',
											hidden: '{!conflictSolutionMessage}'
										}
									}
								]
							}
						]
					},
				]
			},
			{
				xtype: 'fieldcontainer',
				layout: {
					type: 'table',
					columns: 2
				},
				defaults: {
					labelAlign: 'top',
					labelWidth: 150,
					width: 260
				},
				items: [
					{
						xtype: 'bcDisplayField',
						fieldLabel: PSAFS.i18n.text.CURRENT_LINE_STATUS,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.currentState,
						renderer: 'currentLineStatusRenderer',
						fieldStyle: 'font-weight: bold;',
					},
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.SET_DISCOUNT_LINE_STATUS_TO,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.state,
						editable: true,
						queryMode: 'local',
						forceSelection: true,
						margin: '0 0 0 30',
						bind: {
							store: '{availableStateListStore}'
						},
						listeners: {
							select: 'onStateSelect'
						}
					}
				]
			}
		]
	},

	/**
	 * @param protocolRequestCarModelId
	 */
	initDialog: function (protocolRequestCarModelId) {
		this.lookupController().onRefresh(protocolRequestCarModelId);
	}
});