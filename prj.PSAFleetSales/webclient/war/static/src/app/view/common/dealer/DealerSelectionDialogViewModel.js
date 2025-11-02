/**
 * DealerSelectionDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 26-02-2018
 */
Ext.define('PSAFS.view.common.dealer.DealerSelectionDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsDealerSelectionDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils'
	],

	stores: {
		dealerSelectionStore: {
		    type: 'bcKeyValueStore',
			url: 'dealer/readDealers.json',
			proxy: {
		    	extraParams: {
		    		mandantContext: '{mandantContext}'
				}
			}
        }
    },

    data: {
		dealerItemData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view
	}
});