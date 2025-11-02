/**
 * Text Block Browse Grid Model
 *
 * @author bretislav.kindl
 * @since 15.09.2022
 */
Ext.define('SDBP.view.textBlock.browse.TextBlockBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdbpTextBlockBrowseTabViewModel',

    mixins: ['BC.data.mixin.TContextModelMixin'],

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'BC.model.KeyValueModel',
        'BC.store.KeyValueStore',
        'SDBP.EnumMetadata',
        'SDBP.modelGen.planning.monetary.action.TocTextBlockItemOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'textBlock/readTocTextBlockBrowse.json',
            tContext: '{tContext}',
            model: 'SDBP.modelGen.planning.monetary.action.TocTextBlockItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseData',
            },
            proxy: {
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            }
        },
        availableTocCategoryStore: {
            type: 'bcKeyValueStore',
            tContext: '{tContext}',
            url: 'textBlock/getAvailableFilterTocCategoryList.json',
            model: 'BC.model.KeyValueModel',
            addEmptyValue: true
        },
    },

    data: {
        selectedRecord: null,
        gridConfigCode: SDBP.EnumMetadata.grid.TocTextBlockGridViewType.constants.DEFAULT.name,
    }
});