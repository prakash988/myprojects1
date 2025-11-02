/**
 * AdminDetailTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 18-12-2017
 */
Ext.define('PSAFS.view.admin.AdminDetailTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsAdminDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

    data: {
		adminDetailData: null
    }
});