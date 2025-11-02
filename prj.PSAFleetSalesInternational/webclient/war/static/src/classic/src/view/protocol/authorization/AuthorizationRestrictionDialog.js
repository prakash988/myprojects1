/**
 * Authorization Discount Dialog
 *
 * @author bretislav.kindl
 * @since 22.10.2021
 */
Ext.define('PSAFS.view.protocol.authorization.AuthorizationRestrictionDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsAuthorizationRestrictionDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.NumberField',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.util.Format',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionHistoryBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionHistoryItemOTOModel',
		'PSAFS.view.protocol.authorization.AuthorizationRestrictionDialogController',
		'PSAFS.view.protocol.authorization.AuthorizationRestrictionDialogViewModel'
	],

	controller: 'psafsAuthorizationRestrictionDialogController',
	viewModel: {
		type: 'psafsAuthorizationRestrictionDialogViewModel'
	},

	listeners: {
		render: 'onRefresh'
	},

	title: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.UPDATE_HISTORY,
	bind: {
		title: '{title}',
		mode: '{dialogMode}'
	},
	modal: true,
	modeHolder: true,
	width: 885,

	form: {
		bindToRecord: 'dialogData',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'container',
				margin: '0 0 10 0',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				defaults: {
					xtype: 'container',
					margin: '0 20 0 0',
					flex: 1,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},

					defaults: {
						labelWidth: 140
					}
				},
				items: [
					{
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.view.protocol.authorization.AuthorizationRestrictionDialog.field.MANDANT,
								metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.mandant
							},
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.CARMODELCODE,
								metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.carModelCode,
								permissionLevel: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.carModelCodeFieldPermissionLevel.name
							},
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.CARLINENAME,
								metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.carLineName,
								permissionLevel: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.carLineNameFieldPermissionLevel.name
							},
							{
								xtype: 'bcNumberField',
								bind: {
									fieldLabel: '{restrictionFieldLabel}',
									maxValue: '{dialogData.maximalRestrictionValue}',
									minValue: '{dialogData.minimalRestrictionValue}'
								},
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.restrictionValue
							}
						]
					},
					{
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.PROTOCOLAUTHORIZATIONLEVEL,
								metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.protocolAuthorizationLevel
							},
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.CARMODELNAME,
								metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.carModelName,
								permissionLevel: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.carModelNameFieldPermissionLevel.name
							},
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.CARUTILIZATION,
								metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.carUtilization,
								permissionLevel: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.carUtilizationFieldPermissionLevel.name
							},
							{
								xtype: 'bcDisplayField',
								metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.restrictionValueType,
								bind: {
									fieldLabel: '{restrictionValueTypeLabel}'
								}
							}
						]
					},
					{
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.PROTOCOLBEHAVIOR,
								metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.protocolBehavior
							},
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.PROMOCODE,
								metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.promoCode,
								permissionLevel: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTOModel.metadata.protocolAuthorizationRestrictionModificationPermissionLevel.name
							}
						]
					}
				]
			},
			{
				xtype: 'bcBrowseGridPanel',
				gridConfig: 'later',
				bind: {
					store: '{gridStore}',
					gridConfig: '{gridConfig}'
				},
				exportConfig: {
					permissionFieldName: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionHistoryBrowseViewOTOModel.metadata.protocolAuthorizationRestrictionHistoryListExportPermissionLevel.name
				},
				flex: 1,
				height: 200,
				scrollable: true,
				enableColLock: false,
				enableColumnMove: false,
				enableColumnResize: false,
				border: true,
				columnLines: true,
				rowLines: true,
				defaultListenerScope: true,
				columns: function () {
					const m = PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionHistoryItemOTOModel.metadata,
						getCol = BC.utils.ClassicGridUtils.getColumnByType;

					return [
						// getCol({
						// 	text: PSAFS.i18n.text.protocol.authorization.AuthorizationDiscountDialog.column.DISCOUNTVALUETYPE,
						// 	tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationDiscountDialog.column.DISCOUNTVALUETYPE_TOOLTIP,
						// 	metadata: m.discountValueType,
						// 	flex: 1,
						// 	cellTooltip: true
						// }),
						getCol({
							bind: {
								text: '{restrictionFieldLabel}'
							},
							metadata: m.restrictionValue,
							flex: 1,
							cellTooltip: true,
							renderer: function (value) {
								const discountValueType = this.lookupViewModel().get('dialogData.restrictionValueType.id'),
									currency = this.lookupViewModel().get('dialogData.currencySymbol');
								if (currency && discountValueType === PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationRestrictionType.constants.AMOUNT.name) {
									return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER + ' ' + currency);
								} else {
									return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
								}
							}
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.column.CHANGEDAT,
							tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.column.CHANGEDAT_TOOLTIP,
							metadata: m.changedAt,
							flex: 1,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.column.CHANGEDBYUSERNAME,
							tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.column.CHANGEDBYUSERNAME_TOOLTIP,
							metadata: m.changedByUserName,
							flex: 1,
							cellTooltip: true
						})
					]
				}
			}
		]
	}
});