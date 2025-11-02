/**
 * planer einstufung dialog
 *
 * @author Ladislav Solana
 * @since 13-Feb-19
 */

Ext.define('HDSM.view.planer.detail.PlanerJvzEinstufungDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.hdsmPlanerJvzEinstufungDialog',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'BC.component.form.TextArea',
		'BC.component.form.NumberField',
		'BC.utils.BehaviorUtils',
		'HDSM.i18n',
		'HDSM.view.planer.detail.PlanerJvzEinstufungDialogController',
		'HDSM.view.planer.detail.PlanerJvzEinstufungDialogViewModel',
		'HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel',
		'HDSM.modelGen.planer.detail.PlanerModifyJvzITOModel',
		'HDSM.component.Button'
	],

	viewModel: {
		type: 'hdsmPlanerJvzEinstufungDialogViewModel'
	},

	controller: 'hdsmPlanerJvzEinstufungDialogController',

	autoHeight: true,
	closable: true,
	layout: 'fit',
	modal: true,
	width: 1024,
	maxHeight: 768,
	modeHolder: true,

	listeners: {
		render: 'onRender'
	},
	title: HDSM.i18n.text.admin.benutzer.title.JVZ_EINSTUFUNG,
	form: {
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		autoScroll: true,
		bindToRecord: 'headerDataForEinstufung',
		markEditableFields: true,
		trackResetOnLoad: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			HDSM.component.Button.createButtonSave({
				bind: {
					behavior: '{behaviorSaveFormula}'
				},
				handler: 'onSave'
			}),
			HDSM.component.Button.createButtonCancel({
				handler: 'onCancel'
			}),
		],

		fieldDefaults: {
			labelWidth: 150,
			bindOn: 'both'
		},

		items: [
			{
				xtype: 'container',
				layout: {
					type: 'vbox'
				},
				items: [

					{
						xtype: 'bcNumberField',
						fieldLabel: HDSM.i18n.text.text.common.field.label.JVZ,
						bind: {
							value: '{jvz}'
						},
						behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
						flex: 1,
						excludeForm: true
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: HDSM.i18n.text.JVZ_EINSTUFUNG_LW,
						metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.jvzEinstufungLw,
						allowDecimals: false,
						flex: 1
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: HDSM.i18n.text.JVZ_EINSTUFUNG_VFW1,
						metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.jvzEinstufungVfw,
						allowDecimals: false,
						flex: 1
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: HDSM.i18n.text.JVZ_EINSTUFUNG_VB1,
						metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.jvzEinstufungVb,
						allowDecimals: false,
						flex: 1
					},
					{
						xtype: 'bcTextArea',
						fieldLabel: HDSM.i18n.text.text.common.field.label.BEGRUENDUNG,
						metadata: HDSM.modelGen.planer.detail.PlanerModifyJvzITOModel.metadata.begruendung,
						allowBlank: false,
						blankText: 'The textarea is blank',
						msgTarget: 'side',
						width: 994,
						height: 292,
						flex: 1
					},


				]
			}
		]
	}
});
