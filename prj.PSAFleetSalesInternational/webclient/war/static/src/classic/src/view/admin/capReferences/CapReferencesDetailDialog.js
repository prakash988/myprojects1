/**
 * Cap References Detail Dialog
 *
 * @author bretislav.kindl
 * @since 03.03.2022
 */
Ext.define('PSAFS.view.admin.capReferences.CapReferencesDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCapReferencesDetailDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CapReferenceDetailOTOModel'
	],

	width: 500,
	closable: false,
	modal: true,

	modeHolder: true,

	bind: {
		mode: '{capReferenceDetailDialogMode}'
	},

	title: PSAFS.i18n.text.admin.capReferences.CapReferencesDetailDialog.TITLE + ' - ' + +BC.i18n.text.common.btn.details.LABEL,

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: false,
		bindToRecord: 'capReferenceDetailData',
		buttons: [
			'->',
			PSAFS.component.Button.createButtonClose({
				handler: function (btn) {
					btn.up('psafsCapReferencesDetailDialog').hide();
				},
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			xtype: 'bcDisplayField',
			labelWidth: 140,
			align: 'left',
			margin: '3 0 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
		},
		items: [
			{
				fieldLabel: PSAFS.i18n.text.admin.capReferences.CapReferencesDetailDialog.label.LCDVCODE,
				metadata: PSAFS.modelGen.admin.CapReferenceDetailOTOModel.metadata.carModelVersionCode,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.capReferences.CapReferencesDetailDialog.label.CAPREFERENCEEFFECTIVEDATE,
				metadata: PSAFS.modelGen.admin.CapReferenceDetailOTOModel.metadata.capReferenceEffectiveDate,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.capReferences.CapReferencesDetailDialog.label.CAPIDENT,
				metadata: PSAFS.modelGen.admin.CapReferenceDetailOTOModel.metadata.capIdent,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.capReferences.CapReferencesDetailDialog.label.CAPCODE,
				metadata: PSAFS.modelGen.admin.CapReferenceDetailOTOModel.metadata.capCode,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.capReferences.CapReferencesDetailDialog.label.MANDANT,
				renderer: BC.utils.CommonUtils.keyValueItemRenderer(),
				metadata: PSAFS.modelGen.admin.CapReferenceDetailOTOModel.metadata.mandant,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.capReferences.CapReferencesDetailDialog.label.CAPMODELDESCRIPTION,
				metadata: PSAFS.modelGen.admin.CapReferenceDetailOTOModel.metadata.capModelDescription,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.capReferences.CapReferencesDetailDialog.label.DERIVATIVEDESCRIPTION,
				metadata: PSAFS.modelGen.admin.CapReferenceDetailOTOModel.metadata.derivativeDescription,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.capReferences.CapReferencesDetailDialog.label.LATESTCARMODELYEAR,
				metadata: PSAFS.modelGen.admin.CapReferenceDetailOTOModel.metadata.latestCarModelYear,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.capReferences.CapReferencesDetailDialog.label.STATE,
				metadata: PSAFS.modelGen.admin.CapReferenceDetailOTOModel.metadata.state,
			}
		]
	}
});