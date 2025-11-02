/*
  This script creates or alters all generated triggers according to the parameter PARAM_CREATE_OR_ALTER.
  (It was created according to the script v:\prj\PolyErp\Database\trunk\TDMScripts\ExportAllGeneratedTriggers.js.
  03.04.2019, Ladislav Nagy
*/

function main()
{
  var app = System.GetInterface("Application");
  var Model = app.Models.GetObject(0);
  //... parameter in GetObject determines with which model the script should work.
  //0 = first model listed in the Application View, 1 = second model listed in the Application View etc.

  var e, Entity, Trigger, attr, a, isFirstPkField;
  
  var PARAM_FILE_NAME = "v:/prj/HyundaiDeSalesManagement/git/dbl/src/product/tdmscript/ReGenerateTriggers.sql";
  
  var PARAM_CREATE_OR_ALTER = "CREATE";  // set value "CREATE" or "ALTER"

  Model.Lock();

  GeneratedFile = System.CreateObject( "TextStream");
  GeneratedFile.FileName      = PARAM_FILE_NAME;

  for (e=0; e<Model.Entities.count; e++)
  {
    Entity = Model.Entities.GetObject(e);

    // Here you can define future exceptions
    if (Entity.GenerateCode == true) // Generate ARC table only for the tables whose checkbox "Generate" is true 
    {
        // INSERT
        Trigger = PARAM_CREATE_OR_ALTER + " TRIGGER tgai_"+Entity.Name +" ON " + Entity.Name + " AFTER INSERT AS\r\n" +
                    "BEGIN" + "\r\n"                    
                    + "  declare @ID_BENUTZER int\r\n"
                    + "  EXECUTE up_GET_CURRENT_ID_BENUTZER @ID_BENUTZER = @ID_BENUTZER OUTPUT;\r\n\r\n"
                    + "  update " + Entity.Name + "\r\n"
                    + "  set CREATE_DATE = getdate(), \r\n"
                    + "      CREATE_USER = coalesce(@ID_BENUTZER, e.CREATE_USER), \r\n"
                    + "      CHANGE_DATE = getdate(), \r\n"
                    + "      CHANGE_USER = coalesce(@ID_BENUTZER, e.CHANGE_USER) \r\n"
                    + "  from " + Entity.Name + " e join inserted i on (";
      
        // join according to the all PK fields 
        isFirstPkField = 1;
        for (a=0; a<Entity.Attributes.Count; a++)
        { 
            Attribute = Entity.Attributes.GetObject(a);
            if (Attribute.IsPrimaryKey) 
            {
                if (isFirstPkField == 0)
                {
                   Trigger = Trigger + " and ";
                }
                Trigger = Trigger + "e." + Attribute.Name + "= i." + Attribute.Name;
                isFirstPkField = 0; 
            }
        }
        Trigger = Trigger 
                  + "); \r\n"    
                  + "END\r\ngo";
        GeneratedFile.WriteLine(Trigger);
        GeneratedFile.WriteLine("");


        // UPDATE
        Trigger = PARAM_CREATE_OR_ALTER + " TRIGGER tgau_"+Entity.Name +" ON " + Entity.Name + " AFTER UPDATE AS\r\n" +
                    "BEGIN" + "\r\n"                                                          
                      // A test of tgai trigger gives a better option to use special triggers in the future (e.g. for temporary bug fixing).
                      // IF ((SELECT TRIGGER_NESTLEVEL()) > 1) RETURN;                                                                      
                      // Another option might be to add a condition (d.CREATE_DATE is not null or i.CREATE_DATE is null) to two places below (to be tested).
                      
                      // WARNING ... be aware of the following restriction. Lets imagine you create a trigger on a table A that updates other records in the table A.  
                      //             In such a case the after update triggers would not do anything because of the following line of the code.
                    + "  IF ( (SELECT TRIGGER_NESTLEVEL( OBJECT_ID('tgai_"+Entity.Name +"') , 'AFTER' , 'DML' ) ) > 0 ) return;\r\n\r\n"

                    + "  declare @ID_BENUTZER int\r\n"
                    + "  EXECUTE up_GET_CURRENT_ID_BENUTZER @ID_BENUTZER = @ID_BENUTZER OUTPUT;\r\n\r\n"
                    + "  update " + Entity.Name + "\r\n"
                        + "  set CHANGE_DATE = getdate(), \r\n"
                        + "      CHANGE_USER = coalesce(@ID_BENUTZER, e.CHANGE_USER) \r\n"
                        + "  from " + Entity.Name + " e join inserted i on (";
                        
        // join according to the all PK fields 
        isFirstPkField = 1;
        for (a=0; a<Entity.Attributes.Count; a++)
        { 
            Attribute = Entity.Attributes.GetObject(a);
            if (Attribute.IsPrimaryKey) 
            {
                if (isFirstPkField == 0)
                {
                   Trigger = Trigger + " and ";
                }
                Trigger = Trigger + "e." + Attribute.Name + "= i." + Attribute.Name;
                isFirstPkField = 0; 
            }
        }
        Trigger = Trigger 
                  + "); \r\n"    
                  + "\r\n" 
            
                  + "  insert into ARC_" + Entity.Name + " (";
        attr = Entity.Attributes.GetObject(0);
        Trigger = Trigger + attr.Name;
        for (t = 1; t < Entity.Attributes.count; t++)
        {
            attr = Entity.Attributes.GetObject(t);
			var DataTypeAsText = attr.GetDataTypeAsText(null);
            if(DataTypeAsText != "Computed Column")
				Trigger = Trigger + ", " + attr.Name;
        }
        Trigger = Trigger 
                  + ", ARC_CREATE_DATE, ARC_CREATE_USER, WHY_IN_ARC) \r\n"
                  + "  select "
        
        attr = Entity.Attributes.GetObject(0);
        Trigger = Trigger + "d." + attr.Name;
        for (t = 1; t < Entity.Attributes.count; t++)
        {
            attr = Entity.Attributes.GetObject(t);
			var DataTypeAsText = attr.GetDataTypeAsText(null);
            if(DataTypeAsText != "Computed Column")
            Trigger = Trigger + ", d." + attr.Name;
        }

        Trigger = Trigger + ", getdate(), @ID_BENUTZER, 'U' \r\n  from deleted d inner join inserted i on (";
        
        // join according to the all PK fields 
        isFirstPkField = 1;
        for (a=0; a<Entity.Attributes.Count; a++)
        { 
            Attribute = Entity.Attributes.GetObject(a);
            if (Attribute.IsPrimaryKey) 
            {
                if (isFirstPkField == 0)
                {
                   Trigger = Trigger + " and ";
                }
                Trigger = Trigger + "i." + Attribute.Name + "= d." + Attribute.Name;
                isFirstPkField = 0; 
            }
        }
        Trigger = Trigger 
                  + "); \r\n"    
                  + "END\r\ngo";
        
        
        GeneratedFile.WriteLine(Trigger);
        GeneratedFile.WriteLine("");



        // DELETE
        Trigger = PARAM_CREATE_OR_ALTER + " TRIGGER tgad_" + Entity.Name + " ON " + Entity.Name + " AFTER DELETE AS\r\n"
                  + "BEGIN" + "\r\n"
                  + "  declare @ID_BENUTZER int\r\n"
                  + "  EXECUTE up_GET_CURRENT_ID_BENUTZER @ID_BENUTZER = @ID_BENUTZER OUTPUT;\r\n\r\n"
                  + "  insert into ARC_" + Entity.Name + " (";
        attr = Entity.Attributes.GetObject(0);
        Trigger = Trigger + attr.Name;
        for (t = 1; t < Entity.Attributes.count; t++)
        {
            attr = Entity.Attributes.GetObject(t);
			var DataTypeAsText = attr.GetDataTypeAsText(null);
            if(DataTypeAsText != "Computed Column")
            Trigger = Trigger + ", " + attr.Name;
        }
        Trigger = Trigger 
                  + ", ARC_CREATE_DATE, ARC_CREATE_USER, WHY_IN_ARC) \r\n"
                  + "  select "
        
        attr = Entity.Attributes.GetObject(0);
        Trigger = Trigger + "d." + attr.Name;
        for (t = 1; t < Entity.Attributes.count; t++)
        {
            attr = Entity.Attributes.GetObject(t);
			var DataTypeAsText = attr.GetDataTypeAsText(null);
            if(DataTypeAsText != "Computed Column")
            Trigger = Trigger + ", d." + attr.Name;
        }

        Trigger = Trigger 
                  + ", getdate(), @ID_BENUTZER, 'D' from deleted d \r\n"    
                  + "END\r\ngo";
        
        GeneratedFile.WriteLine(Trigger);
        GeneratedFile.WriteLine("");
        GeneratedFile.WriteLine("");
        GeneratedFile.WriteLine("");
    }
  }
  
  GeneratedFile.SaveToFile();  

  Model.UnLock(); //Refresh all window associated with model
}
