/**
 * External System Configuration Detail Model
 *
 * @author mariia.myhulia
 * @since 28.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.external.dialog.ExternalSystemConfigurationDetailModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsExternalSystemConfigurationDetailModel',

    requires: [
        'BC.utils.BehaviorUtils',
    ],

    stores: {

    },


    data: {
        dialogMode: BC.utils.BehaviorUtils.modes.view,

        //private ------------------------------------------------------------------------------------
        /** @type{PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel} */
        externalSystemDetail: null,
    }
});