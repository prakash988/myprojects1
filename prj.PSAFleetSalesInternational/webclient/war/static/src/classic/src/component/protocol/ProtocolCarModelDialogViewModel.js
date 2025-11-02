/**
 * Protocol CarModel Dialog ViewModel
 *
 * @author Vivek.gn
 * @since 09-11-2020
 */
Ext.define('PSAFS.component.protocol.ProtocolCarModelDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolCarModelDialogViewModel',

	requires: [
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.BehaviorUtils'
	],

	formulas: {
		dialogTitle: {
			bind: {
				mode: '{tabMode}'
			},
			get: function (params) {
				let r = PSAFS.i18n.text.component.protocol.ProtocolCarModelDialog.TITLE;
				switch (params.mode) {
					case BC.utils.BehaviorUtils.modes.create:
						r = PSAFS.i18n.text.MODELLGRUPPE_ANLEGEN
						break;
					case BC.utils.BehaviorUtils.modes.edit:
						r = PSAFS.i18n.text.MODELLGRUPPE_BEARBEITEN
						break;

				}

				return r;
			}
		},
	},

	data: {

		/* this is required by car model body...  */
		tabMode: null
	}
});