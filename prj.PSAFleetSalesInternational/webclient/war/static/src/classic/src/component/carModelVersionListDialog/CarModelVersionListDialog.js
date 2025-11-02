/**
 * Car Model Version List Dialog
 *
 * @author bretislav.kindl
 * @since 21.04.2022
 */
Ext.define('PSAFS.component.carModelVersionListDialog.CarModelVersionListDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCarModelVersionListDialog',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.DisplayField',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.carModelVersionListDialog.CarModelVersionListDialogController',
		'PSAFS.component.carModelVersionListDialog.CarModelVersionListDialogViewModel',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelVersionBrowseViewOTOModel',
		'PSAFS.modelGen.admin.CarModelVersionItemOTOModel',
		'PSAFS.modelGen.admin.CarModelVersionListDetailOTOModel'
	],

	viewModel: { type: 'psafsCarModelVersionListDialogViewModel' },
	controller: /*  */ 'psafsCarModelVersionListDialogController',

	/**
	 * @event datachanged
	 */

	scrollable: true,
	modal: true,
	autoWidth: true,
	autoHeight: true,
	minWidth: 1000,
	maxWidth: 1730,
	minHeight: 500,
	maxHeight: 890,
	height: 700,
	closable: false,
	modeHolder: true,
	bind: {
		mode: '{dialogMode}',
		title: '{titleFormula}'
	},

	title: PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.TITLE,


	listeners: {
		render: 'onRefresh'
	},

	form: {
		margin: 0,
		padding: 0,
		trackResetOnLoad: true,
		bindToRecord: 'carModelVersionListDetailData',
		bbar: [
			// PSAFS.component.Button.createButtonClose({
			// 	handler: 'onSetAsDefault',
			// 	modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			// }),
			'->',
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
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				style: 'border: 2px solid gray;',
				margin: '0 0 10 0',
				padding: '0 10',
				height: 68,
				defaults: {
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					flex: 1,
					defaults: {
						xtype: 'bcDisplayField',
						labelStyle: 'font-weight: bold;',
						tooltip: true,
					}
				},
				items: [
					{
						flex: 2,
						items: [
							{
								fieldLabel: PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.label.CARMODELNAME,
								bind: {
									fieldLabel: '{carModelNameLabel}'
								},
								metadata: PSAFS.modelGen.admin.CarModelVersionListDetailOTOModel.metadata.carModelName,
								renderer: 'carModelNameRenderer',
								labelWidth: 190
							}
						]
					},
					{
						flex: 1,
						items: [
							{
								fieldLabel: PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.label.CARLINENAME,
								metadata: PSAFS.modelGen.admin.CarModelVersionListDetailOTOModel.metadata.carLineName,
								labelWidth: 110
							}
						]
					},
					{
						flex: 2,
						items: [
							{
								fieldLabel: PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.field.CURRENTDEFAULTLCDVCODE,
								bind: {
									fieldLabel: '{currentDefaultCarModelVersionCodeLabel}'
								},
								metadata: PSAFS.modelGen.admin.CarModelVersionListDetailOTOModel.metadata.currentDefaultCarModelVersionCode,
								labelWidth: 210
							},
							{
								fieldLabel: PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.field.CURRENTCARMODELVERSIONNAME,
								bind: {
									fieldLabel: '{currentCarModelVersionNameLabel}'
								},
								metadata: PSAFS.modelGen.admin.CarModelVersionListDetailOTOModel.metadata.currentCarModelVersionName,
								labelWidth: 210
							}
						]
					}
				]
			},
			{
				xtype: 'bcBrowseGridPanel',
				height: 500,
				gridConfig: 'later',
				bind: {
					store: '{gridStore}',
					gridConfig: '{gridConfig}',
					selection: '{selection}'
				},
				exportConfig: {
					permissionFieldName: PSAFS.modelGen.admin.CarModelVersionBrowseViewOTOModel.metadata.carModelVersionListExportPermissionLevel.name
				},
				style: {
					border: '1px solid LightGray'
				},
				pagingConfig: {
					buttons: [
						PSAFS.component.Button.createButton({
							text: PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.button.SETASAVERAGE,
							handler: 'setAsAverage',
							hidden: true,
							bind: {
								behavior: '{setAsDefaultBtnBehavior}'
							}
						}),
						PSAFS.component.Button.createButton({
							text: PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.button.DESELECT_DEFAULT_VERSION,
							handler: 'onDeselectDefaultVersion',
							bind: {
								behavior: '{deselectDefaultVersionBehavior}'
							}
						}),
						'-'
					],
					prependButtons: true
				},
				flex: 1,
				scrollable: true,
				columns: function () {
					const mItem = PSAFS.modelGen.admin.CarModelVersionItemOTOModel.metadata,
						getCol = BC.utils.ClassicGridUtils.getColumnByType;

					return [
						getCol({
							text: PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.column.DEFAULTVERSION,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.DEFAULTVERSION,
							metadata: mItem.defaultVersion,
							filter: {
								xtype: 'bcBooleanCombo',
								iconMapper: PSAFS.IconClassMap,
								addEmptyValue: true
							},
							align: 'center',
							style: {
								'text-align': 'center'
							},
							renderer: 'onDefaultVersionRenderer'
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.LCDVCODE,
							bind: {
								text: '{carModelVersionCodeText}',
							},
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.LCDVCODE,
							metadata: mItem.carModelVersionCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARMODELVERSIONNAME,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARMODELVERSIONNAME,
							metadata: mItem.carModelVersionName,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.STATE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.STATE,
							metadata: mItem.state,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.COMMERCIAL_CAR_MODEL_CODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.COMMERCIAL_CAR_MODEL_CODE,
							metadata: mItem.commercialCarModelCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.COMMERCIAL_CAR_MODEL_VERSION_CODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.COMMERCIAL_CAR_MODEL_VERSION_CODE,
							metadata: mItem.commercialCarModelVersionCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.LOGISTIC_CAR_MODEL_VERSION_CODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.LOGISTIC_CAR_MODEL_VERSION_CODE,
							metadata: mItem.logisticCarModelVersionCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CAR_MODEL_SERIE_CODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CAR_MODEL_SERIE_CODE,
							metadata: mItem.carModelSerieCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CAR_MODEL_SPECIAL_SERIE_CODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CAR_MODEL_SPECIAL_SERIE_CODE,
							metadata: mItem.carModelSpecialSerieCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARBODYCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARBODYCODE,
							metadata: mItem.carBodyCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARDESIGNCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARDESIGNCODE,
							metadata: mItem.carDesignCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARENGINECODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARENGINECODE,
							metadata: mItem.carEngineCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARGEARBOXCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARGEARBOXCODE,
							metadata: mItem.carGearBoxCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.COUNTRYCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.COUNTRYCODE,
							metadata: mItem.countryCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CUSTOMERSEGMENTCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CUSTOMERSEGMENTCODE,
							metadata: mItem.customerSegmentCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARMODELYEARCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARMODELYEARCODE,
							metadata: mItem.carModelYearCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARMODELYEARVERSIONCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARMODELYEARVERSIONCODE,
							metadata: mItem.carModelYearVersionCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARUTILIZATIONCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARUTILIZATIONCODE,
							metadata: mItem.carUtilizationCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARFUELTYPECODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARFUELTYPECODE,
							metadata: mItem.carFuelTypeCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARTAXCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARTAXCODE,
							metadata: mItem.carTaxCode,
							cellTooltip: true
						})
					]
				}
			}
		]
	}
});