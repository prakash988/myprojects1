/**
 * Change Benutzer Role Dialog
 *
 * @author adam.dressler
 * @since 16.01.2018
 */
Ext.define('HDSM.view.main.dialogs.ChangeBenutzerRolleDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.hdsmChangeBenutzerRolleDialog',

	requires: [
		'BC.component.form.ComboBox',
		'Ext.data.ArrayStore',
		'Ext.toolbar.Fill',
		'HDSM.model.Mandant',
		'HDSM.i18n'
	],

	height: 150,
	width: 300,
	constrain: true,
	modal: true,
	url: 'login/changeBenutzerLoginPossibility.json',

	title: HDSM.i18n.text.ROLLE_AUSWAHLEN,
	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,

		bbar: [
			'->',
			{
				text: 'OK',
				width: 80,
				formBind: true,
				highlight: true,
				handler: function () {
					/** @type {HDSM.session.BenutzerSessionInfoOTO} */
					const benutzerInfo = BC.Benutzer;
					const benutzerPossibilityIndex = this.up('hdsmChangeBenutzerRolleDialog').query('combobox')[0].getValue();
					/** @type {HDSM.session.BenutzerLoginPossibilityOTO} */
					const selectedBenutzerLoginPossibilities = benutzerInfo.availableBenutzerLoginPossibilities[benutzerPossibilityIndex];

					Ext.Ajax.request({
						url: 'login/changeBenutzerLoginPossibility.json',
						method: 'POST',
						params: {
							mandant: selectedBenutzerLoginPossibilities.mandant.id,
							benutzerRolle: selectedBenutzerLoginPossibilities.benutzerRolle.id
						},
						callback: function () {
							window.location.reload(true);
						}
					});
				}
			}, {
				text: 'Abbrechen',
				highlight: true,
				handler: function () {
					this.up('hdsmChangeBenutzerRolleDialog').hide();
				}
			}],

		items: [{
			xtype: 'bcComboBox',
			name: 'benutzerLoginPossibilities',
			valueField: 'index',
			displayField: 'name',
			margin: '10 0',
			width: 274,
			store: Ext.create('Ext.data.ArrayStore', {
				model: 'HDSM.model.Mandant',
				data: function () {
					/** @type {HDSM.session.BenutzerSessionInfoOTO} */
					const benutzerInfo = BC.Benutzer;
					if (!benutzerInfo) {
						return [];
					}

					/** @type {HDSM.session.BenutzerLoginPossibilityOTO[]} */
					const aBenutzerLoginPossibilities = benutzerInfo.availableBenutzerLoginPossibilities;
					const convertedBenutzerPossibilities = [];

					if (!aBenutzerLoginPossibilities) {
						return [];
					}

					for (let i = 0; i < aBenutzerLoginPossibilities.length; i++) {
						const benutzerPossibility = aBenutzerLoginPossibilities[i];
						const mandant = benutzerPossibility.mandant;
						const benutzerRolle = benutzerPossibility.benutzerRolle;

						convertedBenutzerPossibilities.push([i, benutzerRolle.text + ' - ' + mandant.text]);
					}
					return convertedBenutzerPossibilities;
				}(),
				allowBlank: false
			}),
			allowBlank: false,
			editable: false
		}]
	}
});
