package se.fk.rimfrost.referensdata.erbjudande;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import se.fk.rimfrost.adapter.referensdata.adapter.ReferensdataAdapter;
import se.fk.rimfrost.adapter.referensdata.adapter.ReferensdataException;
import se.fk.rimfrost.framework.referensdata.ErbjudandeReferensdataInterface;
import java.util.UUID;

@ApplicationScoped
public class ErbjudandeReferensdata implements ErbjudandeReferensdataInterface
{
   @Inject
   ReferensdataAdapter referensdataAdapter;

   @Override
   public String getErbjudandeNamn(String id)
   {
      try
      {
         if (id == null)
         {
            throw new IllegalArgumentException("id must not be null");
         }
         return referensdataAdapter.getErbjudande(UUID.fromString(id)).namn();
      }
      catch (ReferensdataException | IllegalArgumentException e)
      {
         throw new RuntimeException(e);
      }

   }
}
