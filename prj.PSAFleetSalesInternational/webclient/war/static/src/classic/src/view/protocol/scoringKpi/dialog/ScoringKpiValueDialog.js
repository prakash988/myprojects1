/**
 * Scoring Kpi Dialog
 *
 * @author ilja.meleskevic
 * @since 13/09/2023
 */
Ext.define('PSAFS.view.protocol.scoringKpi.dialog.ScoringKpiValueDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsScoringKpiValueDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.utils.BehaviorUtils',
		'BC.utils.NumberUtils',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueDetailOTOModel',
		'PSAFS.view.protocol.scoringKpi.dialog.ScoringKpiValueDialogController',
		'PSAFS.view.protocol.scoringKpi.dialog.ScoringKpiValueDialogViewModel'
	],

	viewModel: { type: 'psafsScoringKpiValueDialogViewModel' },
	controller: /*  */ 'psafsScoringKpiValueDialogController',

	title: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueDialog.TITLE,
	modal: true,
	modeHolder: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}',
		title: '{dialogTitle}'
	},
	listeners: {
		render: 'onRefresh'
	},

	layout: 'vbox',
	form: {
		bindToRecord: 'scoringKpiValueDetail',
		margin: 0,
		padding: 0,
		markEditableFields: true,

		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					permissionLevel: '{scoringKpiValueDetail.' + PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueDetailOTOModel.metadata.scoringKpiValueDeletionPermissionLevel.name + '}'
				}
			}),
			'->',
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{scoringKpiValueDetail.' + PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueDetailOTOModel.metadata.scoringKpiValueModificationPermissionLevel.name + '}'
				}
			}),
			BC.component.Button.createButtonClose({
				handler: function (button) {
					button.up('bcFormDialogWindow').destroy();
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onCancelEdit',
			}),
		],

		fieldDefaults: {
			labelWidth: 200,
		},
		items: [
			{
				xtype: 'fieldcontainer',
				layout: 'vbox',
				width: 800,
				// flex: 1,
				combineErrors: false,
				defaults: {
					padding: '0 0 10 0',
				},
				items: [
					{
						xtype: 'bcKeyValueCombo',
						reference: 'scoringKpiValueDialogMarketCombo',
						fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueDialog.fieldLabel.MARKET,
						metadata: PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueDetailOTOModel.metadata.market,
						defaultBindProperty: 'selection',
						queryCaching: false,
						forceSelection: true,
						permissionLevel: PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueDetailOTOModel.metadata.marketFieldPermissionLevel.name,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						bind: {
							store: '{scoringKpiValueDialogMarketStore}',
						},
						listeners: {
							change: 'onMarketSelect'
						},
						width: '100%'
					},
					{
						xtype: 'bcLocalizedEnumCombo',
						enumName: PSAFS.EnumMetadata.protocol.ScoringKpiType.systemName,
						fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueDialog.fieldLabel.SCORINGTYPE,
						metadata: PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueDetailOTOModel.metadata.scoringKpiType,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForEdit,
						forceSelection: true,
						listeners: {
							change: 'onScoringTypeChange'
						},
						width: '100%'
					},
					{
						xtype: 'fieldcontainer',
						reference: 'scoringKpiValueDialogRule',
						fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueDialog.fieldLabel.SCORINGRULE,
						layout: 'hbox',
						width: '100%',
						combineErrors: true,
						defaultType: 'bcNumberField',

						items: [
							{
								xtype: 'bcNumberField',
								fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueDialog.fieldLabel.FROM,
								labelWidth: 50,
								name: 'from',
								format: '>= ' + BC.utils.NumberUtils.formats.INTEGER,
								padding: '0 0 0 0',
								width: 250,
								allowBlank: false,
								metadata: PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueDetailOTOModel.metadata.volumeFrom,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								listeners: {
									change: 'onVolumeFromChange'
								},
							},
							{
								xtype: 'bcNumberField',
								fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueDialog.fieldLabel.TO,
								labelWidth: 50,
								readOnly: true,
								metadata: PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueDetailOTOModel.metadata.volumeTo,
								padding: '0 0 0 50',
								flex: 1
							}
						]
					},
					{
						xtype: 'bcNumberField',
						reference: 'scoringKpiValueDialogPoints',
						fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueDialog.fieldLabel.SCORINGPOINTS,
						metadata: PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueDetailOTOModel.metadata.points,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						listeners: {
							change: 'onScoringPointsChange'
						},
						width: '100%'
					}
				]
			}]
	}
});