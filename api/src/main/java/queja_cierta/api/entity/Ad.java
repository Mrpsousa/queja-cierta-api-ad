package queja_cierta.api.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "TBL_ADS")
public class Ad {

   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
   private UUID id;

   @Column(nullable = false)
   private String title;

   protected Ad() {
      // TO ORM
   }

   public Ad(String title) {
      this.title = title;
   }

   public UUID getId() {
      return id;
   }

   public String getTitle() {
      return title;
   }

   public void setTitle(String title) {
      this.title = title;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      Ad ad = (Ad) o;
      return id != null && id.equals(ad.id);
   }

   @Override
   public int hashCode() {
      return getClass().hashCode();
   }
}
