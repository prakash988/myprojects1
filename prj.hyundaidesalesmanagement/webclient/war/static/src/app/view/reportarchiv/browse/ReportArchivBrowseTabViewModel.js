/**
 * Report Archive browse tab view model
 *
 * @author vladislav.kostka
 * @since 24. 7. 2019
 */
Ext.define('HDSM.view.reportarchiv.browse.ReportArchivBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.hdsmReportArchivBrowseTabViewModel',

    requires: [
        'BC.data.GridStore',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'BC.store.KeyValueStore',
        'HDSM.EnumMetadata',
        'HDSM.modelGen.reportarchiv.ReportArchivItemOTOModel'
    ],

    mixins: ['BC.data.mixin.TContextModelMixin'],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            tContext: '{tContext}',
            url: 'reportArchiv/readBrowse.json',
            model: HDSM.modelGen.reportarchiv.ReportArchivItemOTOModel,
            proxy: {
                extraParams: {
                    gridConfigCode: HDSM.EnumMetadata.grid.VbMonitorGridViewType.constants.DEFAULT.name
                },
                reader: {
                    totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
                    rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
                }
            }
        },
        reportTypStore: {
            type: 'bcKeyValueStore',
            addEmptyValue: true,
            tContext: '{tContext}',
            url: 'reportArchiv/readBrowseReportTyp.json'
        },
        rollenStore: {
            type: 'bcKeyValueStore',
            addEmptyValue: true,
            tContext: '{tContext}',
            url: 'reportArchiv/readBrowseRollenList.json'
        }
    },

    data: {
        gridConfigCode: HDSM.EnumMetadata.grid.VbMonitorGridViewType.constants.DEFAULT
    }
});