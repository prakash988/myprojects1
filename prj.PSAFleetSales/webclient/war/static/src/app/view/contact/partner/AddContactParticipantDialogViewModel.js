/**
 * AddContactParticipantDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 07-02-2018
 */
Ext.define('PSAFS.view.contact.partner.AddContactParticipantDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsAddContactParticipantDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore'
	],

	stores: {
		salutationStore: {
			type: 'bcKeyValueStore',
			url: 'system/readSalutationList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		}
    },

	formulas: {

		isSaveBtnDisabled: function (get) {
			var firstName = get('participantDlgRecord.firstName'),
				lastName = get('participantDlgRecord.lastName');

			return Ext.isEmpty(firstName) || Ext.isEmpty(lastName);
		}
	},

    data: {
		participantDlgMode: null,
		participantDlgRecord: null,
		isCreated: false,
		record: null,
		selectedSalutation: null,
		contactPersonId: null
	}
});