/**
 * Solicitation Request Analysis Dialog - model set selection
 *
 * @author ilja.meleskevic
 * @since 29/11/2023
 */
Ext.define('PSAFS.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsSolicitationRequestAnalysisDialog',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.RadioGroup',
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTOModel'
	],

	modal: true,

	title: PSAFS.i18n.text.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialog.TITLE,
	layout: 'vbox',

	form: {
		margin: 0,
		padding: 0,
		buttons: [
			PSAFS.component.Button.createButtonOk({
				handler: function (button) {
					const dialog = button.up('bcFormDialogWindow'),
						radioGroup = dialog.down('bcRadioGroup');
					let modelSetId;

					if (radioGroup.getValue().id === null) {
						modelSetId = null;
					} else {
						modelSetId = dialog.down('bcComboBox').selection.getId();
					}

					dialog.fireEvent('modelsetselected', modelSetId);
					dialog.destroy();
				},
			}),

			PSAFS.component.Button.createButtonClose({
				handler: function () {
					this.up('bcFormDialogWindow').destroy();
				}
			})
		],

		fieldDefaults: {
			width: 300,
			labelWidth: 250,
			padding: '0 10 0 0',
			grow: true
		},
		items: [
			{
				xtype: 'bcDisplayField',
				value: PSAFS.i18n.text.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialog.TEXT,
				width: 500,
				isTextNoWrap: false
			},
			{
				xtype: 'bcRadioGroup',
				dataPropertyName: BC.ToMetadata.localizedEnumOTO.fields.id.name,
				columns: 1,
				flex: 1, //width issue fix for IE
				vertical: true,
				anchor: '100%',
				listeners: {
					change: function () {
						const comboBox = this.up().down('bcComboBox');
						if (comboBox.disabled) {
							comboBox.setDisabled(false)
						} else {
							comboBox.setDisabled(true);
							comboBox.setValue(null);
						}
					}
				},
				items: [
					{
						boxLabel: PSAFS.i18n.text.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialog.radioGroup.no.LABEL,
						inputValue: null,
						defaultBindProperty: null,
						checked: true,
					},
					{
						boxLabel: PSAFS.i18n.text.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialog.radioGroup.yes.LABEL,
						inputValue: function () {
							return this.up().up().down('bcComboBox').selection.getId();
						},
						defaultBindProperty: null,
					}
				]
			},
			{
				xtype: 'bcComboBox',
				reference: 'carModelSetCombo',
				metadata: PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTOModel.metadata.carModelSetName,
				editable: false,
				forceSelection: true,
				queryCaching: false,
				defaultBindProperty: 'selection',
				disabled: true,
				margin: '10 0 0 30',
				allowBlank: false,
				store: {
					type: 'bcKeyValueStore',
					url: 'protocolSolicitationAnalysis/readAvailableCarModelSetList.json',
					model: 'BC.model.KeyValueModel',
				}
			},
		]
	},
	initComponent: function () {
		this.callParent(arguments);
		const me = this,
			vm = me.getViewModel(),
			proxy = this.down('bcComboBox').getStore().getProxy(),
			tContext = this.lookupViewModel().get('tContext');

		proxy.setExtraParams({ scoringGroupId: vm.get('protocolSolicitationAnalysisData.scoringGroup.id') });
		proxy.setTContext(tContext);

	},

});