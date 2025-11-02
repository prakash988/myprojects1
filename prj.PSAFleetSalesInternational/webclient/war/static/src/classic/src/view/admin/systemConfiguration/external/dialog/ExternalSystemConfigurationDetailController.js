/**
 * External System Configuration Detail Controller
 *
 * @author mariia.myhulia
 * @since 28.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.external.dialog.ExternalSystemConfigurationDetailController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsExternalSystemConfigurationDetailController',

    onRefresh: function () {
        const v = this.getView();

        v.setLoading(true);

        const me = this,
            vm = me.getViewModel(),
            url = 'systemConfiguration/getExternalSystemConfigurationDetail.json',
            params = {
                externalSystemConfigurationId: vm.get('externalSystemConfigurationId')
            };

        BC.utils.RequestUtils
            .ajax({
                url: url,
                params: BC.utils.RequestUtils.encodeRequestParams(params),
                tContext: vm.get('tContext')
            })
            .then(function (result) {
                /** @type{PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel} */
                const data = result.data;

                if (result.success && data) {
                    Ext.suspendLayouts();
                    vm.set('externalSystemDetail', data);
                    Ext.resumeLayouts(true);
                }

            }).always(v.setLoading.bind(v, false))
            .done();
    },


    getMandantName: function(){
        return this.getViewModel().get('externalSystemDetail.mandant.text')
    }

});